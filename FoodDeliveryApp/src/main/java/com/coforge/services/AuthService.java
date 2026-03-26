package com.coforge.services;

import org.springframework.beans.factory.annotation.Autowired;



import org.springframework.stereotype.Service;

import com.coforge.dtos.AuthResponse;
import com.coforge.dtos.LoginDTO;
import com.coforge.dtos.UserDTO;
import com.coforge.entities.User;
import com.coforge.repository.UserRepository;
import com.coforge.security.JwtUtil;

@Service
public class AuthService implements AuthServiceInterface {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private JwtUtil jwtUtil;

	@Override
	public User register(UserDTO dto) {
		// TODO Auto-generated method stub
		User user=new User();
		user.setFname(dto.getFname());
		user.setLname(dto.getLname());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		user.setRole(dto.getRole());
		user.setLocation(dto.getLocation());
		return userRepo.save(user);
	}

	@Override
	public AuthResponse login(LoginDTO dto) {
		// TODO Auto-generated method stub
		String email=dto.getEmail();
		String password=dto.getPassword();
		
		User user=userRepo.findByEmail(email);
		
		if(user==null || !user.getPassword().equals(password)) {
			throw new RuntimeException("Invalid Credentials");
		}
		
		String token=jwtUtil.generateToken(user.getEmail(), user.getRole());
		
		return new AuthResponse(
				token,
				user.getRole(),
				user.getEmail());
	}
	
}	