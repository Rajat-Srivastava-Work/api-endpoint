package com.coforge.exception;

public class RestaurantException extends RuntimeException {
	public RestaurantException() {
	}

	public RestaurantException(String messages) {
		super(messages);
	}

}