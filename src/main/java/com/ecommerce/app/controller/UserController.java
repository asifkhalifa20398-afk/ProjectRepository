package com.ecommerce.app.controller;

import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ecommerce.app.dto.LoginByEmailDTO;
import com.ecommerce.app.dto.LoginByUsernameDTO;
import com.ecommerce.app.dto.OtpRequestDTO;
import com.ecommerce.app.dto.RegistrationRequestDTO;
import com.ecommerce.app.dto.ResponseDTO;
import com.ecommerce.app.dto.VerifyOtpDTO;
import com.ecommerce.app.entity.ProfileEntity;
import com.ecommerce.app.serviceI.UserServiceI;

@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class UserController {
	
	@Autowired
	UserServiceI userServiceI;
	
	ResponseDTO response=new ResponseDTO();
	
	@PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegistrationRequestDTO requestDTO) {
        try {
        	ProfileEntity userData = userServiceI.registerUser(requestDTO);
        	response.setStatusCode(HttpStatus.SC_CREATED);
			response.setMessage("Registration Done Successfully.....");
			return ResponseEntity.ok(response);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
    }
	
	@PostMapping("/by-email/login")
	public ResponseEntity<?> loginByEmail(@RequestBody LoginByEmailDTO request) {
		try {
			String msg = userServiceI.loginByEmail(request);
			response.setStatusCode(HttpStatus.SC_OK);
			response.setMessage(msg);
			return ResponseEntity.ok(response);	 
		} catch (RuntimeException e) {
			response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
		}
	}
	
	@PostMapping("/by-username/login")
	public ResponseEntity<?> loginByUsername(@RequestBody LoginByUsernameDTO request) {
		try {
			String msg = userServiceI.loginByUsername(request);
			response.setStatusCode(HttpStatus.SC_OK);
			response.setMessage(msg);
			return ResponseEntity.ok(response);	 
		} catch (RuntimeException e) {
			response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
		}
	}
	
	@PostMapping("/send-otp")
	public ResponseEntity<?> sendOtp(@RequestBody OtpRequestDTO requestDTO) {
		try {
			userServiceI.sendOtp(requestDTO);
			response.setStatusCode(HttpStatus.SC_OK);
			response.setMessage("OTP Send Successfully");
			return ResponseEntity.ok(response);	 
		} catch (RuntimeException e) {
			response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
		}
	}
	
	@PostMapping("/otp/verify")
    public ResponseEntity<?> verifyOtp(@RequestBody VerifyOtpDTO requestDto) {
        try {
            String msg = userServiceI.verifyOtp(requestDto);
            response.setStatusCode(HttpStatus.SC_OK);
            response.setMessage(msg);
            return ResponseEntity.ok(response);	
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
            return ResponseEntity.ok(response);  
        }
	}
}