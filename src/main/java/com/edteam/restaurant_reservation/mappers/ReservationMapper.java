package com.edteam.restaurant_reservation.mappers;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.edteam.restaurant_reservation.domain.entity.Reservation;
import com.edteam.restaurant_reservation.dto.request.ReservationRequestDTO;
import com.edteam.restaurant_reservation.dto.response.ReservationResponseDTO;

@Component
public class ReservationMapper {
	
	@Autowired
	private ModelMapper modelMapper;
	
	public Reservation toEntity(ReservationRequestDTO reservationRequestDTO) {
		return modelMapper.map(reservationRequestDTO, Reservation.class);
	}
	
	public ReservationResponseDTO toResponseDTO(Reservation reservation) {
		return modelMapper.map(reservation, ReservationResponseDTO.class);
	}
	
	public List<ReservationResponseDTO> toResponseDTOList(List<Reservation> reservations) {
		return reservations.stream().map(this::toResponseDTO).toList();
	}
}
