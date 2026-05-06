package com.edteam.restaurant_reservation.dto.paypal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ApplicationContext {
	
	@JsonProperty("brand_name")
	private String brandName;
	
	@JsonProperty("return_url")
	private String returnURL;
	
	@JsonProperty("cancel_url")
	private String cancelURL;
	
	public ApplicationContext(Builder builder) {
		super();
		this.brandName = builder.brandName;
		this.returnURL = builder.returnURL;
		this.cancelURL = builder.cancelURL;
	}
	
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public String getReturnURL() {
		return returnURL;
	}
	public void setReturnURL(String returnURL) {
		this.returnURL = returnURL;
	}
	public String getCancelURL() {
		return cancelURL;
	}
	public void setCancelURL(String cancelURL) {
		this.cancelURL = cancelURL;
	}
	
	public static Builder builder() {
		return new Builder();
	}
	
	// Clase Builder
	public static class Builder {
		private String brandName;
		private String returnURL;
		private String cancelURL;
		
		public Builder brandName(String brandName) {
			this.brandName = brandName;
			return this;
		}
		
		public Builder returnURL(String returnURL) {
			this.returnURL = returnURL;
			return this;
		}
		
		public Builder cancelURL(String cancelURL) {
			this.cancelURL = cancelURL;
			return this;
		}
		
		public ApplicationContext build() {
			return new ApplicationContext(this);
		}
	}
	
}
