package com.ecommerce.app.dto;

public class CommonIdEmailRequestDTO {
	private String productTokan;
	private String email;
	public String getProductTokan() {
		return productTokan;
	}
	public void setProductTokan(String productTokan) {
		this.productTokan = productTokan;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
}