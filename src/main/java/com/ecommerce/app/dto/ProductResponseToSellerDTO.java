package com.ecommerce.app.dto;

import java.time.LocalDateTime;

public class ProductResponseToSellerDTO {
	private Long productId;
    private String productTokan;
    private String productName;
    private Long price;
    private Integer stock;
    private LocalDateTime createdDateTime;
    private Boolean disabled;
    private Boolean isOutOfStock;
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getProductTokan() {
		return productTokan;
	}
	public void setProductTokan(String productTokan) {
		this.productTokan = productTokan;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public Long getPrice() {
		return price;
	}
	public void setPrice(Long price) {
		this.price = price;
	}
	public Integer getStock() {
		return stock;
	}
	public void setStock(Integer stock) {
		this.stock = stock;
	}
	public LocalDateTime getCreatedDateTime() {
		return createdDateTime;
	}
	public void setCreatedDateTime(LocalDateTime createdDateTime) {
		this.createdDateTime = createdDateTime;
	}
	public Boolean getDisabled() {
		return disabled;
	}
	public void setDisabled(Boolean disabled) {
		this.disabled = disabled;
	}
	public Boolean getIsOutOfStock() {
		return isOutOfStock;
	}
	public void setIsOutOfStock(Boolean isOutOfStock) {
		this.isOutOfStock = isOutOfStock;
	}
}