package com.nt.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
		// Log the exception (optional)
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);

		// return new ResponseEntity<>(ex.getMessage(),
		// HttpStatus.INTERNAL_SERVER_ERROR.MULTI_STATUS.BAD_REQUEST);
	}

}
