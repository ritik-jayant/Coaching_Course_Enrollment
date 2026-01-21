package com.ritik.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ritik.dto.LoginRequestDTO;
import com.ritik.dto.SignupRequestDTO;
import com.ritik.service.AuthService;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	
	@PostMapping("/signup")
	public ResponseEntity<String> signup(@RequestBody SignupRequestDTO request){
		return ResponseEntity.ok(authService.signup(request));
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginRequestDTO request){
		return ResponseEntity.ok(authService.login(request));
	}

}
