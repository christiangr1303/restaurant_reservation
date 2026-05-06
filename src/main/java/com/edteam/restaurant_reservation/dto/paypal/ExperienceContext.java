package com.edteam.restaurant_reservation.dto.paypal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExperienceContext {
	
	@JsonProperty("payment_mehotd_preference")
	private String paymentMethodPreference;
	
	@JsonProperty("brand_name")
	private String brandName;
	
	private String locale;
	
	@JsonProperty("landing_page")
	private String landingPage;
	
	@JsonProperty("user_action")
	private String userAction;
	
	@JsonProperty("return_url")
	private String returnURL;
	
	public ExperienceContext(Builder builder) {
		super();
		this.paymentMethodPreference = builder.paymentMethodPreference;
		this.brandName = builder.brandName;
		this.locale = builder.locale;
		this.landingPage = builder.landingPage;
		this.userAction = builder.userAction;
		this.returnURL = builder.returnURL;
	}
	
	public String getPaymentMethodPreference() {
		return paymentMethodPreference;
	}
	public void setPaymentMethodPreference(String paymentMethodPreference) {
		this.paymentMethodPreference = paymentMethodPreference;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public String getLocale() {
		return locale;
	}
	public void setLocale(String locale) {
		this.locale = locale;
	}
	public String getLandingPage() {
		return landingPage;
	}
	public void setLandingPage(String landingPage) {
		this.landingPage = landingPage;
	}
	public String getUserAction() {
		return userAction;
	}
	public void setUserAction(String userAction) {
		this.userAction = userAction;
	}
	public String getReturnURL() {
		return returnURL;
	}
	public void setReturnURL(String returnURL) {
		this.returnURL = returnURL;
	}
	
	public static Builder builder() {
		return new Builder();
	}
	
	// Clase Builder
	public static class Builder {
		private String paymentMethodPreference;
		private String brandName;
		private String locale;
		private String landingPage;
		private String userAction;
		private String returnURL;
		
		public Builder paymentMethodPreference(String paymentMethodPreference) {
			this.paymentMethodPreference = paymentMethodPreference;
			return this;
		}		
		public Builder brandName(String brandName) {
			this.brandName = brandName;
			return this;
		}
		public Builder locale(String locale) {
			this.locale = locale;
			return this;
		}
		public Builder landingPage(String landingPage) {
			this.landingPage = landingPage;
			return this;
		}
		public Builder userAction(String userAction) {
			this.userAction = userAction;
			return this;
		}
		public Builder returnURL(String returnURL) {
			this.returnURL = returnURL;
			return this;
		}
	}
	
}
