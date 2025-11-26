package com.organizers.management.exception;



import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.organizers.management.enums.ErrorCodeEnum;
import com.organizers.management.pojo.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * GlobalExceptionalHandler handles all exceptions thrown across the application.
 * It provides centralized exception handling for OrganizerException, NoResourceFoundException,
 * and generic exceptions, returning structured ErrorResponse with appropriate HTTP status codes.
 */

@RestControllerAdvice
@Slf4j
public class GlobalExceptionalHandler {


	/**
	 * Handles OrganizerException.
	 * @param e the OrganizerException thrown
	 * @return ResponseEntity containing ErrorResponse with error code, message, and HTTP status from the exception
	 */
	@ExceptionHandler(OrganizerException.class)
	public ResponseEntity<ErrorResponse> handleOrganiZerException(OrganizerException e){
		log.info("handling organizer exception {}",e.getErrorMeesage(),e);
		ErrorResponse response=new ErrorResponse(e.getErrorCode(),e.getErrorMeesage());

		return ResponseEntity.status(e.getHhtpStatus()).body(response);

	}

	/**
	 * Handles NoResourceFoundException.
	 * @param ex the NoResourceFoundException thrown
	 * @return ResponseEntity containing ErrorResponse with resource not found error code, message, and HTTP 404 status
	 */
	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<ErrorResponse> handleNoResourceFoundException(
			NoResourceFoundException ex) {
		log.error("Handling NoResourceFoundException: {}", ex.getMessage(), ex);

		ErrorResponse error = new ErrorResponse(
				ErrorCodeEnum.RESOURCE_NOT_FOUND.getCode(), 
				ErrorCodeEnum.RESOURCE_NOT_FOUND.getMessage());

		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND); 
	}

	/**
	 * Handles all other generic exceptions.
	 * @param e the Exception thrown
	 * @return ResponseEntity containing ErrorResponse with generic error code, message, and HTTP 500 status
	 */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handlePaypalException(Exception e){
		log.info("handling organizer exception {}",e);
		ErrorResponse response=new ErrorResponse(ErrorCodeEnum.GENERIC_ERROR.getCode(),

				ErrorCodeEnum.GENERIC_ERROR.getMessage());

		return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);

	}



}
