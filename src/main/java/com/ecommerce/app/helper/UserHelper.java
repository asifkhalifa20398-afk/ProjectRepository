package com.ecommerce.app.helper;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.app.entity.OtpTokenEntity;
import com.ecommerce.app.entity.ProfileEntity;
import com.ecommerce.app.repository.OtpTokenRepository;
import com.ecommerce.app.utility.CommonFunction;

@Service
public class UserHelper {
	
	@Autowired
	OtpTokenRepository otpTokenRepository;
	
	@Autowired
	CommonFunction commonFunction;

	public void createOtpEntity(ProfileEntity profileEntity, OtpTokenEntity entity) {
		entity.setProfileId(profileEntity.getProfileId());
		entity.setMobileNumber(profileEntity.getMobileNumber());
	    
	    // Set the new expiration date-time for the OTP token
	    LocalDateTime expirationDateTime = LocalDateTime.now().plusMinutes(5);
	    entity.setExpirationDateTime(expirationDateTime);
	    entity.setEmail(profileEntity.getEmail());
	        
	    String otp = commonFunction.generateOtp();
	    entity.setToken(otp);
	    entity.setCreatedDateTime(LocalDateTime.now());
	    otpTokenRepository.save(entity);
	    
	    // send otp
	   commonFunction.sendOtpToNumber(profileEntity.getMobileNumber(), otp);	
	}

}
