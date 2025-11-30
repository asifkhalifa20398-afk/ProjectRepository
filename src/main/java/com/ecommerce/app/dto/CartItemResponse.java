package com.ecommerce.app.dto;

import java.time.LocalDateTime;

public class CartItemResponse {
	private Long cartItemId;
    private Integer quantity;
    private LocalDateTime addedDateTime;
    private ProductResponse product;
	public Long getCartItemId() {
		return cartItemId;
	}
	public void setCartItemId(Long cartItemId) {
		this.cartItemId = cartItemId;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public LocalDateTime getAddedDateTime() {
		return addedDateTime;
	}
	public void setAddedDateTime(LocalDateTime addedDateTime) {
		this.addedDateTime = addedDateTime;
	}
	public ProductResponse getProduct() {
		return product;
	}
	public void setProduct(ProductResponse product) {
		this.product = product;
	}
}