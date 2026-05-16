package com.sathya.employee.exception;

public class MethodArgumentNotValidException extends RuntimeException {
	MethodArgumentNotValidException(String message){
		super(message);
	}
}
