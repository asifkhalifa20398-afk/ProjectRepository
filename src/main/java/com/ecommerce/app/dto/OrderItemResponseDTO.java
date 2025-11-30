package com.ecommerce.app.dto;

public class OrderItemResponseDTO {

    private Long orderItemId;
    private Integer quantity;
    private Long  perPiecePrice;
    private Long totalPrice;

    private Object product;

	public Long getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(Long orderItemId) {
		this.orderItemId = orderItemId;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Long getPerPiecePrice() {
		return perPiecePrice;
	}

	public void setPerPiecePrice(Long perPiecePrice) {
		this.perPiecePrice = perPiecePrice;
	}

	public Long getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(Long totalPrice) {
		this.totalPrice = totalPrice;
	}

	public Object getProduct() {
		return product;
	}

	public void setProduct(Object product) {
		this.product = product;
	}
}