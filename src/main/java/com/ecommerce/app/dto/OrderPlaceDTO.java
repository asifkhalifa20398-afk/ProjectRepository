package com.ecommerce.app.dto;

import java.util.List;

public class OrderPlaceDTO {
    private String email;
    private List<Long> cartItemIds;
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public List<Long> getCartItemIds() {
		return cartItemIds;
	}
	public void setCartItemIds(List<Long> cartItemIds) {
		this.cartItemIds = cartItemIds;
	} 
}