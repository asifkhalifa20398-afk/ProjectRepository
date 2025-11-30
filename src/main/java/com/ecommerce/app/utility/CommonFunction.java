package com.ecommerce.app.utility;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.app.repository.ProductRepository;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

@Service
public class CommonFunction {
	
	@Autowired
	TwilioCredentials twilioCredentials;
	
	@Autowired
	ProductRepository productRepository;
	
	 public String generateOtp() {
	        int otp = (int) (Math.random() * 900000) + 100000;
	        return String.valueOf(otp);
	 }
	 
	 public void sendOtpToNumber(String toMobile, String otp) {
		 Message.creator(
				 new PhoneNumber("+91" + toMobile),  // receiver number
				 new PhoneNumber(twilioCredentials.PHONENUMBER),        // your Twilio number
				 "Your OTP is: " + otp
				 ).create();
	 }
	 
	 public String generateUniqueProductToken() {
		 String token;
		 do {
			 token = generateProductTokan();
		 } while (productRepository.existsByProductTokan(token));
		 return token;
	 }

	 
	 public String generateProductTokan() {
		 String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		 StringBuilder sb = new StringBuilder(7);

		 for (int i = 0; i < 7; i++) {
			 int index = (int) (Math.random() * chars.length());
			 sb.append(chars.charAt(index));
		 }
		 return sb.toString();
	 }

}