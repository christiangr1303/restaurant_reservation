package com.edteam.restaurant_reservation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edteam.restaurant_reservation.dto.request.AuthRequestDTO;
import com.edteam.restaurant_reservation.dto.request.SignUpRequestDTO;
import com.edteam.restaurant_reservation.dto.response.AuthResponseDTO;
import com.edteam.restaurant_reservation.dto.response.UserProfileResponseDTO;
import com.edteam.restaurant_reservation.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/sign-in")
	public ResponseEntity<AuthResponseDTO> signIn(@RequestBody AuthRequestDTO authRequest) {
		AuthResponseDTO authResponse = userService.signIn(authRequest);
		return new ResponseEntity<>(authResponse, HttpStatus.OK);
	}
	
	@PostMapping("/sign-up")
	public ResponseEntity<UserProfileResponseDTO> register(@RequestBody @Validated SignUpRequestDTO signupRequestDTO) {
		UserProfileResponseDTO userProfileResponseDTO = userService.signup(signupRequestDTO);
		return new ResponseEntity<>(userProfileResponseDTO, HttpStatus.CREATED);
	}
	
}
