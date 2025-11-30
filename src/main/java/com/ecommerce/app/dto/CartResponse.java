package com.ecommerce.app.dto;

import java.util.List;

public class CartResponse {
    private Long cartId;
    private Long profileId;
    private List<CartItemResponse> cartItems;
    
	public Long getCartId() {
		return cartId;
	}
	public void setCartId(Long cartId) {
		this.cartId = cartId;
	}
	public Long getProfileId() {
		return profileId;
	}
	public void setProfileId(Long profileId) {
		this.profileId = profileId;
	}
	public List<CartItemResponse> getCartItems() {
		return cartItems;
	}
	public void setCartItems(List<CartItemResponse> cartItems) {
		this.cartItems = cartItems;
	}
}