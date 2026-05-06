package com.edteam.restaurant_reservation.dto.paypal;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OrderRequest {
	
	private String intent;
	
	@JsonProperty("purchase_units")
	private List<PurchaseUnit> purchaseUnits;
	
	@JsonProperty("application_context")
	private ApplicationContext applicationContext;
	
	public String getIntent() {
		return intent;
	}
	public void setIntent(String intent) {
		this.intent = intent;
	}
	public List<PurchaseUnit> getPurchaseUnits() {
		return purchaseUnits;
	}
	public void setPurchaseUnits(List<PurchaseUnit> purchaseUnits) {
		this.purchaseUnits = purchaseUnits;
	}
	public ApplicationContext getApplicationContext() {
		return applicationContext;
	}
	public void setApplicationContext(ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
	}
	
}
