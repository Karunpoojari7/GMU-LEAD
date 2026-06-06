package com.gmu.auth.users.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gmu.auth.dto.LoginRequest;
import com.gmu.auth.dto.RegisterRequest;
import com.gmu.auth.exceptions.BadRequestException;
import com.gmu.auth.exceptions.ConflictException;
import com.gmu.auth.exceptions.NotFoundException;
import com.gmu.auth.exceptions.UnauthorizedException;
import com.gmu.auth.security.UserPrincipal;
import com.gmu.auth.token.entity.RefreshToken;
import com.gmu.auth.token.service.IRefreshTokenService;
import com.gmu.auth.user.dto.UserResponse;
import com.gmu.auth.users.constants.UserRole;
import com.gmu.auth.users.entity.Users;
import com.gmu.auth.users.repo.UserRepository;
import com.gmu.auth.utils.EmployeeIdGenerator;
import com.gmu.auth.utils.JwtUtil;
import com.gmu.auth.config.CookieProperties;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AuthServiceImpl implements IAuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private IRefreshTokenService refreshTokenService;

	@Autowired
	private CookieProperties cookieProperties;

	@Autowired
	private EmployeeIdGenerator employeeIdGenerator;

	@Autowired
	private JwtUtil jwtUtil;

	/**
	 * Create counsellor
	 */
	@Override
	public UserResponse createCounsellor(RegisterRequest request) {
		return createUser(request, UserRole.COUNSELLOR);
	}

	/**
	 * Create lead manager
	 */
	@Override
	public UserResponse createLeadManager(RegisterRequest request) {
		return createUser(request, UserRole.LEAD_MANAGER);
	}

	/**
	 * Create admin
	 */
	@Override
	public UserResponse createAdmin(RegisterRequest request) {
		return createUser(request, UserRole.ADMIN);
	}

	@Override
	public UserResponse getUser() {
		// TODO Auto-generated method stub
		UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication()
				.getPrincipal();

		Optional<Users> userOptional = userRepository.findByEmpId(userPrincipal.userId());

		if (userOptional.isEmpty()) {
			throw new NotFoundException("User Not Found");
		}

		Users user = userOptional.get();

		if (!user.isActive()) {
			throw new BadRequestException(
				    "Your account is currently inactive. Please contact your administrator."
				);
		}

		UserResponse response = UserResponse.builder().active(user.isActive()).createdAt(user.getCreatedAt())
				.email(user.getEmail()).id(user.getId()).userId(user.getEmpId()).name(user.getName()).role(user.getRole().toString()).build();

		return response;

	}

	/**
	 * Common reusable user creation logic
	 */
	private UserResponse createUser(RegisterRequest request, UserRole role) {

		UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication()
				.getPrincipal();

		// ✅ Check duplicate email
		userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
			throw new ConflictException("Email already exists");
		});

		// ✅ Build entity
		Users user = Users.builder().name(request.getName()).email(request.getEmail())
				.empId(employeeIdGenerator.generateEmployeeId()).password(passwordEncoder.encode(request.getPassword()))
				.createdBy(userPrincipal.userId()).role(role).build();

		// ✅ Save user
		Users savedUser = userRepository.save(user);

		// ✅ Return DTO
		return mapToUserResponse(savedUser);
	}

	/**
	 * Entity -> DTO mapper
	 */
	private UserResponse mapToUserResponse(Users user) {

		return UserResponse.builder().id(user.getId()).name(user.getName()).email(user.getEmail())
				.role(user.getRole().name()).active(user.isActive()).locked(user.isLocked())
				.createdAt(user.getCreatedAt()).userId(user.getEmpId()).build();
	}

	@Transactional
	@Override
	public void login(LoginRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub

		log.info(request.getEmail());

		Users user = userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new NotFoundException("Account Not Found"));

		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {

			throw new NotFoundException("Invalid credentials");
		}

		if (!user.isActive()) {

			throw new BadRequestException("Account disabled");
		}

		if (user.isLocked()) {

			throw new BadRequestException("Account locked");
		}

		String accessToken = jwtUtil.generateAccessToken(user);

		RefreshToken refreshToken = refreshTokenService.createToken(user);

		Cookie accessCookie = buildAccessCookie(accessToken);

		Cookie refreshCookie = buildRefreshCookie(refreshToken.getToken());

		response.addCookie(accessCookie);

		response.addCookie(refreshCookie);

	}

	@Override
	public void refreshToken(HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub

		String refreshTokenValue = extractRefreshToken(request);

		RefreshToken oldToken = refreshTokenService.validateToken(refreshTokenValue);

		Users user = oldToken.getUser();

		refreshTokenService.revokeToken(oldToken.getToken());

		RefreshToken newRefreshToken = refreshTokenService.createToken(user);

		String newAccessToken = jwtUtil.generateAccessToken(user);

		response.addCookie(buildAccessCookie(newAccessToken));

		response.addCookie(buildRefreshCookie(newRefreshToken.getToken()));

	}

	@Override
	public void logout(HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub

		String refreshToken = extractRefreshToken(request);

		refreshTokenService.revokeToken(refreshToken);

		response.addCookie(deleteCookie("access_token"));

		response.addCookie(deleteCookie("refresh_token"));

	}

	private String extractRefreshToken(HttpServletRequest request) {

		if (request.getCookies() == null) {

			throw new UnauthorizedException("Refresh token missing");
		}

		for (Cookie cookie : request.getCookies()) {

			if ("refresh_token".equals(cookie.getName())) {

				return cookie.getValue();
			}
		}

		throw new UnauthorizedException("Refresh token missing");
	}

	private Cookie buildAccessCookie(String accessToken) {

		Cookie cookie = new Cookie("access_token", accessToken);

		cookie.setHttpOnly(true);

		cookie.setSecure(cookieProperties.isSecure());

		cookie.setPath("/");

		cookie.setMaxAge(15 * 60);

		return cookie;
	}

	private Cookie buildRefreshCookie(String refreshToken) {

		Cookie cookie = new Cookie("refresh_token", refreshToken);

		cookie.setHttpOnly(true);

		cookie.setSecure(cookieProperties.isSecure());

		cookie.setPath("/");

		cookie.setMaxAge(30 * 24 * 60 * 60);

		return cookie;
	}

	private Cookie deleteCookie(String name) {

		Cookie cookie = new Cookie(name, null);

		cookie.setHttpOnly(true);

		cookie.setSecure(cookieProperties.isSecure());

		cookie.setPath("/");

		cookie.setMaxAge(0);

		return cookie;
	}

}
