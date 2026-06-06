package com.gmu.auth.users.service;

import com.gmu.auth.dto.LoginRequest;
import com.gmu.auth.dto.RegisterRequest;
import com.gmu.auth.user.dto.UserResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface IAuthService {

	
	/**
     * Creates new user
     *
     * @param request registration payload
     * @return created user response
     */
    public UserResponse createCounsellor(RegisterRequest request);
    
    public UserResponse createLeadManager(RegisterRequest request);

    public UserResponse createAdmin(RegisterRequest request);
    
    public UserResponse getUser();
    
    public void login(LoginRequest request,HttpServletResponse response);
    
    public void refreshToken(HttpServletRequest request,HttpServletResponse response);
    
    public void logout(HttpServletRequest request, HttpServletResponse response);
	
	
}
