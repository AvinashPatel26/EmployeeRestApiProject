package com.sathya.employee.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor

public class APIErrorResponse {
	
private String message;
private LocalDateTime dateTime;
private int statusCode;
}
