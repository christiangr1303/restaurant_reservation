package com.edteam.restaurant_reservation.domain.entity;

import java.time.LocalDateTime;

import com.edteam.restaurant_reservation.domain.enums.ReservationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="reservations")
public class Reservation {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="restaurant_id", nullable=false)
	private Restaurant restaurant;
	
	@ManyToOne
	@JoinColumn(name="client_id", nullable=false)
	private User client;
	
	@Column(name="reservation_date", nullable=false)
	private LocalDateTime reservationDate;
	
	@Column(name="number_of_people", nullable=false)
	private int numberOfPeople;
	
	@Enumerated(EnumType.STRING)
	@Column(name="status", nullable=false)
	private ReservationStatus status;
	
	@Column(name="additional_info")
	private String additionalInfo;
	
	@Column(name="total_amount", nullable=false)
	private Double totalAmount;
	
	public Reservation() {
		super();
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Restaurant getRestaurant() {
		return restaurant;
	}
	public void setRestaurant(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	public User getClient() {
		return client;
	}
	public void setClient(User client) {
		this.client = client;
	}
	public LocalDateTime getReservationDate() {
		return reservationDate;
	}
	public void setReservationDate(LocalDateTime reservationDate) {
		this.reservationDate = reservationDate;
	}
	public int getNumberOfPeople() {
		return numberOfPeople;
	}
	public void setNumberOfPeople(int numberOfPeople) {
		this.numberOfPeople = numberOfPeople;
	}
	public ReservationStatus getStatus() {
		return status;
	}
	public void setStatus(ReservationStatus status) {
		this.status = status;
	}
	public String getAdditionalInfo() {
		return additionalInfo;
	}
	public void setAdditionalInfo(String additionalInfo) {
		this.additionalInfo = additionalInfo;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	
	public void calculateTotalAmount() {
		this.totalAmount = this.numberOfPeople * restaurant.getPricePerPerson();
	}
	
}
