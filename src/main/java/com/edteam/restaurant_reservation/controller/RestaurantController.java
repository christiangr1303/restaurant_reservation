package com.edteam.restaurant_reservation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edteam.restaurant_reservation.dto.response.RestaurantResponseDTO;
import com.edteam.restaurant_reservation.service.RestaurantService;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
	
	@Autowired
	private RestaurantService restaurantService;
	
	@GetMapping("/page")
	public ResponseEntity<Page<RestaurantResponseDTO>> getAllRestaurants(
		@PageableDefault(size=5) Pageable pageable) {
		Page<RestaurantResponseDTO> restaurants = restaurantService.getAllRestaurants(pageable);
		return ResponseEntity.ok(restaurants);
	}
	
	@GetMapping("/page/district")
	public ResponseEntity<Page<RestaurantResponseDTO>> findByDistrictName(
			@RequestParam String districtName,
			@PageableDefault(sort="name", size=5) Pageable pageable) {
		Page<RestaurantResponseDTO> restaurants = restaurantService.getRestaurantByDistrictName(districtName, pageable);
		return ResponseEntity.ok(restaurants);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<RestaurantResponseDTO> getRestaurantById(@PathVariable Long id) {
		RestaurantResponseDTO restaurant = restaurantService.getRestaurant(id);
		return ResponseEntity.ok(restaurant);
	}
	
}
