package com.edteam.restaurant_reservation.mappers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.edteam.restaurant_reservation.domain.entity.User;
import com.edteam.restaurant_reservation.dto.request.SignUpRequestDTO;
import com.edteam.restaurant_reservation.dto.response.AuthResponseDTO;
import com.edteam.restaurant_reservation.dto.response.UserProfileResponseDTO;

@Component
public class UserMapper {
	
	@Autowired
	private ModelMapper modelMapper;
	
	public User toUser(SignUpRequestDTO signupRequestDTO) {
		return modelMapper.map(signupRequestDTO, User.class);
	}
	
	public UserProfileResponseDTO toUserProfileResponseDTO(User user) {
		return modelMapper.map(user, UserProfileResponseDTO.class);
	}
	
	public AuthResponseDTO toAuthResponseDTO(String token, UserProfileResponseDTO userProfile) {
		AuthResponseDTO authResponseDTO = new AuthResponseDTO();
		authResponseDTO.setToken(token);
		authResponseDTO.setUser(userProfile);
		return authResponseDTO;
	}
}
