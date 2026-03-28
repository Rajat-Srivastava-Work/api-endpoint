package com.coforge.controllers;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.dtos.AuthResponse;
import com.coforge.dtos.LoginDTO;
import com.coforge.dtos.UserDTO;
import com.coforge.entities.User;
import com.coforge.services.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {
	@Autowired
	private AuthService service;
	
	@PostMapping("/register")
	public User register(@Valid @RequestBody UserDTO dto) {
		return service.register(dto);
	}
	
	@PostMapping("/login")
	public AuthResponse login(@RequestBody LoginDTO dto) {
		return service.login(dto);
	}

}