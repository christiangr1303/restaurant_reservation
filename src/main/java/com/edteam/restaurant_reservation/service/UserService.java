package com.edteam.restaurant_reservation.service;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.edteam.restaurant_reservation.domain.entity.User;
import com.edteam.restaurant_reservation.domain.enums.Role;
import com.edteam.restaurant_reservation.dto.request.AuthRequestDTO;
import com.edteam.restaurant_reservation.dto.request.SignUpRequestDTO;
import com.edteam.restaurant_reservation.dto.response.AuthResponseDTO;
import com.edteam.restaurant_reservation.dto.response.UserProfileResponseDTO;
import com.edteam.restaurant_reservation.exception.BadRequestException;
import com.edteam.restaurant_reservation.exception.ResourceNotFoundException;
import com.edteam.restaurant_reservation.mappers.UserMapper;
import com.edteam.restaurant_reservation.repository.UserRepository;
import com.edteam.restaurant_reservation.security.TokenProvider;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final UserMapper userMapper;
	
	private final TokenProvider tokenProvider;
	private final AuthenticationManagerBuilder authenticateManagerBuilder;
	
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder,
			UserMapper userMapper, TokenProvider tokenProvider, AuthenticationManagerBuilder authenticationManagerBuilder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.userMapper = userMapper;
		this.tokenProvider = tokenProvider;
		this.authenticateManagerBuilder = authenticationManagerBuilder;
	}
	
	public AuthResponseDTO signIn(AuthRequestDTO authRequest) {
		
		// Objeto de autenticación no autenticado
		UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
				authRequest.getEmail(),
				authRequest.getPassword()
		);
		// AuthenticationManager valida credenciales
		Authentication authentication = authenticateManagerBuilder.getObject().authenticate(authenticationToken);
		// Guarda al usuario autenticado en el contexto
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		String accessToken = tokenProvider.createAccessToken(authentication);
		UserProfileResponseDTO userProfileDTO = findByEmail(authRequest.getEmail());
		
		return userMapper.toAuthResponseDTO(accessToken, userProfileDTO);
	}
	
	public UserProfileResponseDTO signup(SignUpRequestDTO signupFormDTO) {
		boolean emailAlreadyExists = userRepository.existsByEmail(signupFormDTO.getEmail());
		
		if (emailAlreadyExists) {
			throw new BadRequestException("El email ya esta siendo usado por otro usuario");
		}
		
		User user = userMapper.toUser(signupFormDTO);
		user.setPassword(passwordEncoder.encode(signupFormDTO.getPassword()));
		user.setRole(Role.USER);
		
		userRepository.save(user);
		
		return userMapper.toUserProfileResponseDTO(user);
	}
	
	public UserProfileResponseDTO findByEmail(String email) {
		User user = userRepository.findOneByEmail(email)
				.orElseThrow(ResourceNotFoundException::new);
		
		return userMapper.toUserProfileResponseDTO(user);
	}
	
}
