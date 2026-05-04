package com.edteam.restaurant_reservation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edteam.restaurant_reservation.dto.request.ReservationRequestDTO;
import com.edteam.restaurant_reservation.dto.response.ReservationResponseDTO;
import com.edteam.restaurant_reservation.service.ReservationService;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
	
	@Autowired
	private ReservationService reservationService;
	
	@PostMapping
	public ResponseEntity<ReservationResponseDTO> createReservation(
			@RequestBody @Validated ReservationRequestDTO reservationRequestDTO) {
		
		ReservationResponseDTO reservationResponseDTO = reservationService.createReservation(reservationRequestDTO);		
		return new ResponseEntity<>(reservationResponseDTO, HttpStatus.CREATED);
	}
	
	@GetMapping("/my-reservations")
	public ResponseEntity<List<ReservationResponseDTO>> getMyReservations() {
		List<ReservationResponseDTO> reservations = reservationService.getReservationsByClientId();
		return new ResponseEntity<>(reservations, HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<ReservationResponseDTO> getReservationById(@PathVariable Long id) {
		ReservationResponseDTO reservation = reservationService.getReservationById(id);
		return new ResponseEntity<>(reservation, HttpStatus.OK);
	}
	
}
