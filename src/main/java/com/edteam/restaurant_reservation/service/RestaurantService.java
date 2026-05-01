package com.edteam.restaurant_reservation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.edteam.restaurant_reservation.domain.entity.Restaurant;
import com.edteam.restaurant_reservation.dto.response.RestaurantResponseDTO;
import com.edteam.restaurant_reservation.exception.ResourceNotFoundException;
import com.edteam.restaurant_reservation.mappers.RestaurantMapper;
import com.edteam.restaurant_reservation.repository.RestaurantRepository;

@Service
public class RestaurantService {
	
	@Autowired
	private RestaurantRepository restaurantRepository;
	
	@Autowired
	private RestaurantMapper restaurantMapper;
	
	public Page<RestaurantResponseDTO> getAllRestaurants(Pageable pageable) {
		Page<Restaurant> restaurants = restaurantRepository.findAll(pageable);
		return restaurants.map(restaurantMapper::toResponseDTO);
	}
	
	public Page<RestaurantResponseDTO> getRestaurantByDistrictName(String districtName, Pageable pageable) {
		Page<Restaurant> restaurants = restaurantRepository.findByDistrictName(districtName, pageable);
		return restaurants.map(restaurantMapper::toResponseDTO);
	}
	
	public RestaurantResponseDTO getRestaurant(Long id) {
		Restaurant restaurant = restaurantRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + id));
		return restaurantMapper.toResponseDTO(restaurant);
	}
	
}
