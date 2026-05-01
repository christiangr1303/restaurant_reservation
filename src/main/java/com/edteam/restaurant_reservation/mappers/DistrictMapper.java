package com.edteam.restaurant_reservation.mappers;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.edteam.restaurant_reservation.domain.entity.District;
import com.edteam.restaurant_reservation.dto.response.DistrictResponseDTO;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class DistrictMapper {
	
	@Autowired
	private ModelMapper modelMapper;
	
	public DistrictResponseDTO toResponseDTO(District district) {
		return modelMapper.map(district, DistrictResponseDTO.class);
	}
	
	public List<DistrictResponseDTO> toResponseDTOList(List<District> districts) {
		return districts.stream().map(this::toResponseDTO).toList();
	}
	
}
