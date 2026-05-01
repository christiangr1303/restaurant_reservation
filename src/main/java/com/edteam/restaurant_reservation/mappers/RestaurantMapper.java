package com.edteam.restaurant_reservation.mappers;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.edteam.restaurant_reservation.domain.entity.Restaurant;
import com.edteam.restaurant_reservation.dto.response.RestaurantResponseDTO;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class RestaurantMapper {
	
	@Autowired
	private ModelMapper modelMapper;
	
	public RestaurantResponseDTO toResponseDTO(Restaurant restaurant) {
		return modelMapper.map(restaurant, RestaurantResponseDTO.class);
	}
	
	public List<RestaurantResponseDTO> toResponseDTOList(List<Restaurant> restaurants) {
		return restaurants.stream().map(this::toResponseDTO).toList();
	}
	
}
