package com.ecommerce.app.dto;

public class ProductDisableRequestDTO {
	private Long productId;
	private Boolean isDisable;
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Boolean getIsDisable() {
		return isDisable;
	}
	public void setIsDisable(Boolean isDisable) {
		this.isDisable = isDisable;
	}
}