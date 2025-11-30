package com.ecommerce.app.entity;

import jakarta.persistence.*;

@Entity
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemId;
    private Long orderId;
    private Long productId;
    private String productTokan;
    private Integer quantity;
    private Long  perPiecePrice;
    private Long totalPrice;
        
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
	public Long getOrderItemId() {
		return orderItemId;
	}
	public void setOrderItemId(Long orderItemId) {
		this.orderItemId = orderItemId;
	}
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getProductTokan() {
		return productTokan;
	}
	public void setProductTokan(String productTokan) {
		this.productTokan = productTokan;
	}
}