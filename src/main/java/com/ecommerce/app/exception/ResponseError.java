package com.ecommerce.app.exception;
public class ResponseError {

	private String msg;
	private int StatusCode;
	
	public int getStatusCode() {
		return StatusCode;
	}

	public void setStatusCode(int statusCode) {
		StatusCode = statusCode;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public ResponseError(int statusCode, String msg) {
		super();
		this.msg = msg;
		StatusCode = statusCode;
	}

	public ResponseError() {
		super();
	}
	
}
