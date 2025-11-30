package com.ecommerce.app.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private Long profileId;
    private LocalDateTime orderDate;
    private String status;
    private Long totalOrderPrice;
    
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public Long getProfileId() {
		return profileId;
	}
	public void setProfileId(Long profileId) {
		this.profileId = profileId;
	}
	public LocalDateTime getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getTotalOrderPrice() {
		return totalOrderPrice;
	}
	public void setTotalOrderPrice(Long totalOrderPrice) {
		this.totalOrderPrice = totalOrderPrice;
	}
}