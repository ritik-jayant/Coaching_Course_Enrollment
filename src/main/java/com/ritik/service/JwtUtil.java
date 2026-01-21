package com.ritik.service;

import org.springframework.stereotype.Component;

import com.ritik.entity.User;

@Component
public class JwtUtil {
	
	public String generateToken(User user) {
        return "DUMMY_TOKEN";
    }

}
