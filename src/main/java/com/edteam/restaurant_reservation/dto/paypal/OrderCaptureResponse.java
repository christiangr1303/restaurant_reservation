package com.edteam.restaurant_reservation.dto.paypal;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OrderCaptureResponse {

	private String status;
	
	@JsonProperty("purchase_units")
	private List<PurchaseUnit> purchaseUnits;
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<PurchaseUnit> getPurchaseUnits() {
		return purchaseUnits;
	}
	public void setPurchaseUnits(List<PurchaseUnit> purchaseUnits) {
		this.purchaseUnits = purchaseUnits;
	}
	
}
