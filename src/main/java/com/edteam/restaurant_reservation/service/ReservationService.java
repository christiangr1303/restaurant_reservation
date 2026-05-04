package com.edteam.restaurant_reservation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.edteam.restaurant_reservation.domain.entity.Reservation;
import com.edteam.restaurant_reservation.domain.entity.Restaurant;
import com.edteam.restaurant_reservation.domain.entity.User;
import com.edteam.restaurant_reservation.domain.enums.ReservationStatus;
import com.edteam.restaurant_reservation.dto.request.ReservationRequestDTO;
import com.edteam.restaurant_reservation.dto.response.ReservationResponseDTO;
import com.edteam.restaurant_reservation.exception.ResourceNotFoundException;
import com.edteam.restaurant_reservation.mappers.ReservationMapper;
import com.edteam.restaurant_reservation.repository.ReservationRepository;
import com.edteam.restaurant_reservation.repository.RestaurantRepository;
import com.edteam.restaurant_reservation.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class ReservationService {
	
	@Autowired
	private ReservationRepository reservationRepository;
	
	@Autowired
	private RestaurantRepository restaurantRepository;
	
	@Autowired
	private UserRepository userRepository;	
	
	@Autowired
	private ReservationMapper reservationMapper;
	
	@Transactional
	public ReservationResponseDTO createReservation(ReservationRequestDTO reservationRequestDTO) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		User user = userRepository.findOneByEmail(authentication.getName())
				.orElseThrow(() -> new ResourceNotFoundException("User not found by username"));
		
		Restaurant restaurant = restaurantRepository.findById(reservationRequestDTO.getRestaurantId())
				.orElseThrow(() -> new ResourceNotFoundException("restaurant not found by id"));
		
		Reservation reservation = reservationMapper.toEntity(reservationRequestDTO);
		reservation.setRestaurant(restaurant);
		reservation.setClient(user);
		reservation.setStatus(ReservationStatus.PENDING);
		reservation.calculateTotalAmount();
		
		reservation = reservationRepository.save(reservation);
		return reservationMapper.toResponseDTO(reservation);
	}
	
	public List<ReservationResponseDTO> getReservationsByClientId() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		User user = userRepository.findOneByEmail(authentication.getName())
				.orElseThrow(() -> new ResourceNotFoundException("User not found by username"));
		
		List<Reservation> reservations = reservationRepository.findByClientId(user.getId());
		return reservationMapper.toResponseDTOList(reservations);
	}
	
	public ReservationResponseDTO getReservationById(Long reservationId) {
		Reservation reservation = reservationRepository.findById(reservationId)
				.orElseThrow(() -> new ResourceNotFoundException("Reservation not found"));
		
		return reservationMapper.toResponseDTO(reservation);
	}
	
	@Transactional
	public Reservation confirmReservationPayment(Long reservationId) {
		Reservation reservation = reservationRepository.findById(reservationId)
				.orElseThrow(ResourceNotFoundException::new);
		
		reservation.setStatus(ReservationStatus.PAID);
		return reservationRepository.save(reservation);
	}
}
