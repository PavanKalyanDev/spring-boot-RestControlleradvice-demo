package com.example.demo.errorcom;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorResponse {
	private int statusid;
	private String message;
	 private LocalDateTime timestamp;

}
