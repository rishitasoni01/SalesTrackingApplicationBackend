package com.dollop.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
		
		@ExceptionHandler(ResourceNotFoundException.class)
		public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
			ErrorResponse error = ErrorResponse.builder().timestamp(LocalDateTime.now()).status(404)
					.message(ex.getMessage()).build();
			return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
		}


		@ExceptionHandler(Exception.class)
		public ResponseEntity<ErrorResponse> handleAlreadyExists(Exception ex,
				HttpServletRequest request) {
			
			ErrorResponse error = ErrorResponse.builder().timestamp(LocalDateTime.now()).status(400)
					.message(ex.getMessage()).build();
			
			return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
		}
		
	}
