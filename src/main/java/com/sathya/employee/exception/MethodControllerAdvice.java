package com.sathya.employee.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.employee.model.APIErrorResponse;

@RestControllerAdvice
public class MethodControllerAdvice {
	  @ExceptionHandler(MethodArgumentNotValidException.class)
	  public ResponseEntity<APIErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
		  APIErrorResponse apiErrorResponse = new APIErrorResponse();
	        apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
	        apiErrorResponse.setMessage(ex.getMessage());
	        apiErrorResponse.setDateTime(LocalDateTime.now());

	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                             .header("error info", "Validation failed")
	                             .body(apiErrorResponse);
	  }
}


