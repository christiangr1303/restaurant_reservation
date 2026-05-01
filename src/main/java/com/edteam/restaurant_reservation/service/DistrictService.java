package com.edteam.restaurant_reservation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edteam.restaurant_reservation.domain.entity.District;
import com.edteam.restaurant_reservation.dto.response.DistrictResponseDTO;
import com.edteam.restaurant_reservation.mappers.DistrictMapper;
import com.edteam.restaurant_reservation.repository.DistrictRepository;

import jakarta.transaction.Transactional;

@Service
public class DistrictService {
	
	@Autowired
	private DistrictRepository districtRepository;
	
	@Autowired
	private DistrictMapper districtMapper;
	
	@Transactional
	public List<DistrictResponseDTO> getAllDistricts() {
		List<District> districts = districtRepository.findAll();
		return districtMapper.toResponseDTOList(districts);
	}
	
}
