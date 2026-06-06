package com.gmu.auth.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.gmu.auth.config.BootstrapAdminProperties;
import com.gmu.auth.sequence.entity.EmployeeSequence;
import com.gmu.auth.sequence.repo.EmployeeSequenceRepository;
import com.gmu.auth.users.constants.UserRole;
import com.gmu.auth.users.entity.Users;
import com.gmu.auth.users.repo.UserRepository;
import com.gmu.auth.utils.EmployeeIdGenerator;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Component
public class StartupRunner implements CommandLineRunner {

	private final UserRepository userRepository;
	private final EmployeeSequenceRepository employeeSequenceRepository;
	private final PasswordEncoder passwordEncoder;
	private final BootstrapAdminProperties properties;
	private final EmployeeIdGenerator employeeIdGenerator;

	@Override
	@Transactional
	public void run(String... args) {

		initializeEmployeeSequence();

		createDefaultAdmin();
	}

	private void initializeEmployeeSequence() {

		if (employeeSequenceRepository.existsById(1L)) {
			return;
		}

		EmployeeSequence sequence = new EmployeeSequence();

		sequence.setId(1L);
		sequence.setNextValue(1L);

		employeeSequenceRepository.save(sequence);

		log.info("Employee sequence initialized");
	}

	private void createDefaultAdmin() {

		if (!properties.isEnabled()) {

			log.info("Admin bootstrap disabled");

			return;
		}

		String email = properties.getEmail();

		if (userRepository.existsByEmail(email)) {

			log.info("Admin user already exists: {}", email);

			return;
		}

		Users admin = new Users();
		admin.setName("GMU-ADMIN");

		admin.setEmpId(employeeIdGenerator.generateEmployeeId()); // or use EmployeeIdGenerator

		admin.setEmail(email);

		admin.setPassword(passwordEncoder.encode(properties.getPassword()));

		admin.setRole(UserRole.ADMIN);

		userRepository.save(admin);

		log.warn("""
				==================================================
				DEFAULT ADMIN CREATED

				Email : {}

				IMPORTANT:
				Change the password immediately.
				==================================================
				""", email);
	}
}