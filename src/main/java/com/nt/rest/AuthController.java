package com.nt.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.AuthRequest;
import com.nt.util.JwtUtil;
@RestController
public class AuthController {
	
//	@GetMapping("/home")
//	public String home() {
//		return "home page";
//	}

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired	
	private JwtUtil jwtUtil;
	
	@PostMapping("/token")
	public String generateToken(@RequestBody AuthRequest authRequest) {
		try {
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
		return jwtUtil.generateToken(authRequest.getUsername());
		//return "JWT token";
		}catch (Exception e) {
			throw e;
		}
	}
}
