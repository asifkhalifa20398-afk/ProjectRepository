package com.ecommerce.app.dto;

import java.time.LocalDateTime;

public class RegisterDataDTO {
	
	private int regId;
	
	private String email;

	private boolean active=false;

    private boolean profileApproved=false;
    
    private String flNm;
    
    private String mobNo;
    
    private boolean admin=false;
    
    private boolean dummy=false;
    
    private boolean loggdIn=false;
    
    private String crtdBy;
	
	private LocalDateTime crtdTm;
	
	private String usrNm;

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public boolean isProfileApproved() {
		return profileApproved;
	}

	public void setProfileApproved(boolean profileApproved) {
		this.profileApproved = profileApproved;
	}

	public boolean isAdmin() {
		return admin;
	}

	public void setAdmin(boolean admin) {
		this.admin = admin;
	}

	public boolean isDummy() {
		return dummy;
	}

	public void setDummy(boolean dummy) {
		this.dummy = dummy;
	}

	public boolean isLoggdIn() {
		return loggdIn;
	}

	public void setLoggdIn(boolean loggdIn) {
		this.loggdIn = loggdIn;
	}

	public String getCrtdBy() {
		return crtdBy;
	}

	public void setCrtdBy(String crtdBy) {
		this.crtdBy = crtdBy;
	}

	public LocalDateTime getCrtdTm() {
		return crtdTm;
	}

	public void setCrtdTm(LocalDateTime crtdTm) {
		this.crtdTm = crtdTm;
	}

	public String getUsrNm() {
		return usrNm;
	}

	public void setUsrNm(String usrNm) {
		this.usrNm = usrNm;
	}

	public int getRegId() {
		return regId;
	}

	public void setRegId(int regId) {
		this.regId = regId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFlNm() {
		return flNm;
	}

	public void setFlNm(String flNm) {
		this.flNm = flNm;
	}

	public String getMobNo() {
		return mobNo;
	}

	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}  
}
