package com.ritik.service;

import java.util.HashSet;
import java.util.Set;

import com.ritik.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.ritik.dto.LoginRequestDTO;
import com.ritik.dto.SignupRequestDTO;
import com.ritik.entity.Role;
import com.ritik.repository.RoleRepository;
import com.ritik.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	
	
	public String signup(SignupRequestDTO request) {
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		
		Set<Role> roles = new HashSet<>();
		if(request.getRoles() != null) {
			for(String roleName : request.getRoles()) {
				Role role = roleRepository.findByName(roleName)
						.orElseThrow(() -> new RuntimeException("Role not found:"+ roleName));
				roles.add(role);
			}
		}
		
		
		User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(roles);

        userRepository.save(user);
		return "User Register Successfully";
	}
	
	
	
	
	
	
	public String login(LoginRequestDTO request) {
		User user = userRepository.findByEmail(request.getEmail())
                .filter(u -> passwordEncoder.matches(request.getPassword(), u.getPassword()))
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

		return jwtUtil.generateToken(user);
	
	}

	public AuthService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder,
			JwtUtil jwtUtil) {
		super();
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}
	
	
	
}
