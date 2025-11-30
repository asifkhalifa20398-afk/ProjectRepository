package com.ecommerce.app.utility;

import org.springframework.stereotype.Service;

import com.twilio.Twilio;

import jakarta.annotation.PostConstruct;

@Service
public class TwilioCredentials {
	public static final String ACCOUNTSID= "AC6f830e2549fa8e0db62d76eb27ae180d";
	public static final String AUTHTOKEN= "efa6f76ade969b533fa3cd8dc2918695";
	public static final String PHONENUMBER= "+18557109442";
	
	public static final String F2SKEY = "aXvVGT9MgqdcPmetlK6YzxRwpDb3WH4A0jnJsu1EiokNhLSQZya3D6HTZ9kCs0Br7yfwGROedFjMJciK";
	
	
	@PostConstruct
    public void init() {
        Twilio.init(ACCOUNTSID, AUTHTOKEN);
    }
}
