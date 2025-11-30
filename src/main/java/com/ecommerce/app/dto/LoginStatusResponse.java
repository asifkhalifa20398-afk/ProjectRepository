package com.ecommerce.app.dto;

public class LoginStatusResponse {
	
	    private boolean loggedIn;
	    private String message;
    	    
	    public boolean isLoggedIn() {
			return loggedIn;
		}

		public void setLoggedIn(boolean loggedIn) {
			this.loggedIn = loggedIn;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public LoginStatusResponse() {
			super();
		}

		public LoginStatusResponse(boolean loggedIn, String message) {
	        this.loggedIn = loggedIn;
	        this.message = message;
	    }
}
