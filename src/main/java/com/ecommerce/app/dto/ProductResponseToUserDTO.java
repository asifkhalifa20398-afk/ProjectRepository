package com.ecommerce.app.dto;

public class ProductResponseToUserDTO {
	private String productName;
    private Long price;
    private Integer stock;
    private Boolean isOutOfStock;
    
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
	public Boolean getIsOutOfStock() {
		return isOutOfStock;
	}
	public void setIsOutOfStock(Boolean isOutOfStock) {
		this.isOutOfStock = isOutOfStock;
	}
}