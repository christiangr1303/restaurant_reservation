package com.edteam.restaurant_reservation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edteam.restaurant_reservation.dto.response.DistrictResponseDTO;
import com.edteam.restaurant_reservation.service.DistrictService;

@RestController
@RequestMapping("/districts")
public class DistrictController {

	@Autowired
	private DistrictService districtService;
	
	@GetMapping
	public ResponseEntity<List<DistrictResponseDTO>> getAllDistricts() {
		List<DistrictResponseDTO> districts = districtService.getAllDistricts();
		return ResponseEntity.ok(districts);
	}
	
}
