package com.dash.user.service.usersrvice.exception;

public class ResourceNotFoundException extends RuntimeException {
    
	public ResourceNotFoundException() {
		super("Resource Not found Exception  on the Server !!!");
	}
	
	public ResourceNotFoundException(String message) {
		super(message);
	}
}
