package com.sathya.employee.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.employee.model.APIErrorResponse;

@RestControllerAdvice
public class DepartmentControllerAdvice {
@ExceptionHandler(IllegalDepartmentArgumentException.class)

public ResponseEntity<APIErrorResponse> handleIllegalDepartment(IllegalDepartmentArgumentException ex){
	APIErrorResponse apiErrorResponse = new APIErrorResponse();
	apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
	apiErrorResponse.setMessage(ex.getMessage());
	apiErrorResponse.setDateTime(LocalDateTime.now());
	
	return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						 .header("info", "the request can't be executed")
						 .body(apiErrorResponse);
}
}
