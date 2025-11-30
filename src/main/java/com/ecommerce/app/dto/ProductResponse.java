package com.ecommerce.app.dto;

public class ProductResponse {
    private Long productId;
    private String productTokan;
    private String productName;
    private Long price;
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
}