package com.ecommerce.app.dto;

public class CartTotalResponse {
    private Long profileId;
    private Integer totalItems;
    private Long finalTotalPrice;
	public Long getProfileId() {
		return profileId;
	}
	public void setProfileId(Long profileId) {
		this.profileId = profileId;
	}
	public Integer getTotalItems() {
		return totalItems;
	}
	public void setTotalItems(Integer totalItems) {
		this.totalItems = totalItems;
	}
	public Long getFinalTotalPrice() {
		return finalTotalPrice;
	}
	public void setFinalTotalPrice(Long finalTotalPrice) {
		this.finalTotalPrice = finalTotalPrice;
	} 
}