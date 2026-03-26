package com.coforge.services;

import com.coforge.dtos.AuthResponse;

import com.coforge.dtos.LoginDTO;
import com.coforge.dtos.UserDTO;
import com.coforge.entities.User;

public interface AuthServiceInterface {
	User register(UserDTO dto);
	AuthResponse login(LoginDTO dto);
}
