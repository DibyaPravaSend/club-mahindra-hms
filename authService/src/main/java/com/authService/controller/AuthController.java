package com.authService.controller;

import com.authService.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.authService.dto.APIResponse;
import com.authService.dto.LoginDto;
import com.authService.dto.UserDto;
import com.authService.entity.User;
import com.authService.service.AuthService;
import com.authService.service.JwtService;


	
	
	@RestController
	@RequestMapping("/api/v1/auth/")
	public class AuthController {
		
		private final UserRepository userRepository;
		private final AuthService authService;
		private final AuthenticationManager authManager;
		private final JwtService jwtService;
		

		AuthController(UserRepository userRepository, AuthService authService,AuthenticationManager authManager,JwtService jwtService) {
			this.userRepository = userRepository;
			this.authService = authService;
			this.authManager = authManager;
			this.jwtService = jwtService;
		}
		
		 @PostMapping("/register")
		    public ResponseEntity<APIResponse<String>> register(@RequestBody UserDto dto) {
		        APIResponse<String> response = authService.register(dto);
		        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
		    }
		 

	 
		 
		 @PostMapping("/login")
		 public ResponseEntity<APIResponse<String>> loginCheck(@RequestBody LoginDto loginDto) {
		     APIResponse<String> response = new APIResponse<>();

		     UsernamePasswordAuthenticationToken token = 
		         new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());

		     try {
		         Authentication authenticate = authManager.authenticate(token);
		         if (authenticate.isAuthenticated()) {
		             String jwtToken = jwtService.generateToken(loginDto.getUsername(),
		                 authenticate.getAuthorities().iterator().next().getAuthority());

		             response.setMessage("Login Successful");
		             response.setStatus(200);
		             response.setData(jwtToken);  // return JWT
		             return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
		         }
		     } catch (Exception e) {
		         e.printStackTrace();
		     }

		     response.setMessage("Failed");
		     response.setStatus(401);
		     response.setData("Unauthorized");
		     return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
		 }
		 
		 @GetMapping("/get-user")
		 public User getUserByUsername(String username) {
			 return userRepository.findByUsername(username);
		 }


	
}
