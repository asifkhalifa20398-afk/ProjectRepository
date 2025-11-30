package com.ecommerce.app.serviceI;

import com.ecommerce.app.dto.LoginByEmailDTO;
import com.ecommerce.app.dto.LoginByUsernameDTO;
import com.ecommerce.app.dto.OtpRequestDTO;
import com.ecommerce.app.dto.RegistrationRequestDTO;
import com.ecommerce.app.dto.VerifyOtpDTO;
import com.ecommerce.app.entity.ProfileEntity;

public interface UserServiceI {
	String loginByEmail(LoginByEmailDTO request);
	String loginByUsername(LoginByUsernameDTO request);
	void sendOtp(OtpRequestDTO requestDTO);
	String verifyOtp(VerifyOtpDTO requestDto);
	ProfileEntity registerUser(RegistrationRequestDTO requestDTO);
}