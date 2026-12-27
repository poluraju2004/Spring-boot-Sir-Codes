package com.example.demo.dto;

import com.example.demo.exception.StudentNotFoundException;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

	private int statusCode;
	private String message;
	private long timestamp;
}
