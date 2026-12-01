package com.stayease.common.exception;

import java.util.Map;
import java.util.stream.Collectors;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// 404 - Resource Not Found
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handelNotFound(
			ResourceNotFoundException ex, WebRequest request) {

		return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request, null);

	}
	
	
	// 400 - Business rule violation
	@ExceptionHandler(BusinessRuleException.class)
	public ResponseEntity<ApiErrorResponse> handelBusinessRules(BusinessRuleException ex, WebRequest request){
		
		return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request, null);
	}
	
	// 409 Conflict
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<ApiErrorResponse> handleConflic(ConflictException ex, WebRequest request){
		
		return buildResponse(HttpStatus.CONFLICT, ex.getMessage(), request, null);
	}
	
	// 400 - DTO validation errors
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handelValidation(MethodArgumentNotValidException ex, WebRequest request ){
		
		Map<String, String> errors = ex.getBindingResult()
									   .getFieldErrors()
									   .stream()
									   .collect(Collectors.toMap(
											   error -> error.getField(), 
											   error -> error.getDefaultMessage()));
		
		return buildResponse(HttpStatus.BAD_REQUEST, "Validation failed.", request, errors);
	}
	
	// 400 - Invalid request parameter validation
	@ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiErrorResponse> handleConstraintViolation(
            ConstraintViolationException ex,
            WebRequest request) {

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request,
                null
        );
    }
	
	
	// 400 - Invalid JSON or incorrect data type
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidJson(
            HttpMessageNotReadableException ex,
            WebRequest request) {

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Invalid request body or JSON format",
                request,
                null
        );
    }

    // 409 - Database constraint violation
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiErrorResponse> handleDatabaseConflict(
            DataIntegrityViolationException ex,
            WebRequest request) {

        return buildResponse(
                HttpStatus.CONFLICT,
                "The operation conflicts with existing data",
                request,
                null
        );
    }

    // 500 - Unexpected errors
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleUnexpected(
            Exception ex,
            WebRequest request) {

        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred",
                request,
                null
        );
    }


	private ResponseEntity<ApiErrorResponse> buildResponse(HttpStatus status,
            String message,
            WebRequest request,
            Map<String, String> validationErrors) {

		String path = request.getDescription(false).replace("uri=", "");
		
		ApiErrorResponse response = new ApiErrorResponse(status.value(), 
														status.getReasonPhrase(), 
														message, 
														path, 
														null);
		
		return ResponseEntity.status(status).body(response);
	}
}
