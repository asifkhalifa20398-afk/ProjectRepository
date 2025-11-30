package com.ecommerce.app.serviceimpl;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.ecommerce.app.dto.LoginByEmailDTO;
import com.ecommerce.app.dto.LoginByUsernameDTO;
import com.ecommerce.app.dto.OtpRequestDTO;
import com.ecommerce.app.dto.RegistrationRequestDTO;
import com.ecommerce.app.dto.VerifyOtpDTO;
import com.ecommerce.app.entity.OtpTokenEntity;
import com.ecommerce.app.entity.ProfileEntity;
import com.ecommerce.app.helper.UserHelper;
import com.ecommerce.app.repository.OtpTokenRepository;
import com.ecommerce.app.repository.ProfileRepository;
import com.ecommerce.app.serviceI.UserServiceI;
import com.ecommerce.app.utility.TwilioCredentials;

@Service
public class UserServiceImpl implements UserServiceI {

	@Autowired
	ProfileRepository profileRepository;
	
	@Autowired
	BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	TwilioCredentials twilioCredentials;
	
	@Autowired
	OtpTokenRepository otpTokenRepository;
	
	@Autowired 
	UserHelper userHelper;

	@Override
	public ProfileEntity registerUser(RegistrationRequestDTO requestDTO) {
		
		Optional<ProfileEntity> emailCheck = profileRepository.findByEmail(requestDTO.getEmail());
		if(emailCheck.isPresent()) {
			throw new RuntimeException("Email Id already present...");
		}
		
		Optional<ProfileEntity> usernameCheck = profileRepository.findByUsernameIgnoreCase(requestDTO.getUsername());
		if(usernameCheck.isPresent()) {
			throw new RuntimeException("Username already present...");
		}
		
		Optional<ProfileEntity> mobnoCheck = profileRepository.findByMobileNumber(requestDTO.getMobileNumber());
		if(mobnoCheck.isPresent()) {
			throw new RuntimeException("Mobile Number already present...");
		}
		
		if (requestDTO.getEmail() == null || requestDTO.getEmail().trim().isEmpty()) {
            throw new RuntimeException("Email is required");
        }
        if (!requestDTO.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new RuntimeException("Invalid email format");
        }

        if (requestDTO.getFullName() == null || requestDTO.getFullName().trim().isEmpty()) {
            throw new RuntimeException("Full name is required");
        }

        if (requestDTO.getMobileNumber() == null || requestDTO.getMobileNumber().trim().isEmpty()) {
            throw new RuntimeException("Mobile number is required");
        }
       
        if (!requestDTO.getMobileNumber().matches("^[0-9]{10}$")) {
			throw new RuntimeException("Mobile Number is invalid...");
		}
		
        if (requestDTO.getPassword() == null || requestDTO.getPassword().trim().isEmpty()) {
            throw new RuntimeException("Password is required");
        }
        if (requestDTO.getPassword().length() < 6) {
            throw new RuntimeException("Password must be at least 6 characters");
        }

        if (requestDTO.getUsername() == null || requestDTO.getUsername().trim().isEmpty()) {
            throw new RuntimeException("Username is required");
        }

        ProfileEntity entity = new ProfileEntity();
        entity.setEmail(requestDTO.getEmail().trim());
        
        // Encrypt the password
        String encryptedPassword = passwordEncoder.encode(requestDTO.getPassword());
        entity.setPassword(encryptedPassword.trim());
        entity.setFullName(requestDTO.getFullName().trim());
        entity.setMobileNumber(requestDTO.getMobileNumber().trim());
        entity.setUsername(requestDTO.getUsername().trim());
        
        return profileRepository.save(entity);
	}

	@Override
	public String loginByEmail(LoginByEmailDTO request) {
		if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new RuntimeException("Email is required");
        }
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new RuntimeException("Password is required");
        }

        Optional<ProfileEntity> emailCheck = profileRepository.findByEmail(request.getEmail());
        if(!emailCheck.isPresent()) {
        	throw new RuntimeException("Invalid Email Id..");
        }

        // Compare encrypted password with raw password
        boolean isMatch = passwordEncoder.matches(request.getPassword(), emailCheck.get().getPassword());
        
        if (!isMatch) {
            throw new RuntimeException("Invalid email or password");
        }
        
        return "Login Successfully...";		
	}

	@Override
	public String loginByUsername(LoginByUsernameDTO request) {
		if (request.getUsername() == null || request.getUsername().isBlank()) {
            throw new RuntimeException("Username is required");
        }
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new RuntimeException("Password is required");
        }

        Optional<ProfileEntity> usernameCheck = profileRepository.findByUsernameIgnoreCase(request.getUsername());
		if(!usernameCheck.isPresent()) {
			throw new RuntimeException("Invalid Username...");
		}

        boolean isMatch = passwordEncoder.matches(request.getPassword(), usernameCheck.get().getPassword());
                
        if (!isMatch) {
            throw new RuntimeException("Password Is Incorrect");
        }
        
        return "Login Successfully...";		
	}

	@Override
	public void sendOtp(OtpRequestDTO requestDTO) {
		
		Optional<ProfileEntity> userData = profileRepository.findByMobileNumber(requestDTO.getMobileNumber()) ;
		
		if(!userData.isPresent()) {
			throw new RuntimeException("Invalid Mobile Number..");
		}
		
		Optional<OtpTokenEntity> otpCheck = otpTokenRepository.findByEmail(userData.get().getEmail());
		
		if(otpCheck.isPresent()) {
			OtpTokenEntity entity = otpCheck.get();
			userHelper.createOtpEntity(userData.get(), entity);
		} else {
			OtpTokenEntity entity = new OtpTokenEntity();;
			userHelper.createOtpEntity(userData.get(), entity);
		}
	}

	@Override
	public String verifyOtp(VerifyOtpDTO requestDto) {
		Optional<OtpTokenEntity> optionalOtpToken = otpTokenRepository.findByMobileNumber(requestDto.getMobileNumber());
		
		if (!optionalOtpToken.isPresent()) {	
			throw new RuntimeException("OTP Not Found..");
		}
		
		if(LocalDateTime.now().isAfter(optionalOtpToken.get().getExpirationDateTime())) {
			throw new RuntimeException("OTP Is Expired..");
		}
		
		if(!requestDto.getOtp().equalsIgnoreCase(optionalOtpToken.get().getToken())) {
			throw new RuntimeException("Invalid OTP...Enter Correct OTP..");
		}
		
		// Delete the OTP token after successful verification
		otpTokenRepository.delete(optionalOtpToken.get());
		return "OTP Verify Successfully...";
	}
}
