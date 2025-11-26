package com.organizers.management.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrganizerException extends RuntimeException {

	/**
	 * Custom exception class representing errors related to Organizer operations.
	 * 
	 * This exception extends RuntimeException and carries additional information
	 * to provide meaningful error responses to the frontend.
	 * 
	 * Fields:
	 * - errorCode: Unique code identifying the type of error (used for tracking and frontend handling).
	 * - errorMeesage: Human-readable error message describing the problem.
	 * - hhtpStatus: HTTP status to return in the response.
	 * 
	 * Usage:
	 * - Throw this exception in the service or controller layer when an Organizer-related
	 *   error occurs, such as missing data, duplicate entries, or invalid input.
	 * - Can be handled globally by a @RestControllerAdvice class to send
	 *   structured error responses to the frontend.
	 */

	private static final long serialVersionUID = 1L;

	private final String errorCode;

	private final String errorMeesage;

	private final HttpStatus hhtpStatus;

	public OrganizerException(String errorCode, String errorMessage, HttpStatus hhtpStatus){
		super(errorMessage);
		this.errorCode=errorCode;
		this.errorMeesage=errorMessage;
		this.hhtpStatus=hhtpStatus;
	}

}
