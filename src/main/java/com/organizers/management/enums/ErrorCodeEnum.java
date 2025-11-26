package com.organizers.management.enums;

import lombok.Getter;

@Getter
/**
 * Enum representing standardized error codes and messages used by the backend.
 * 
 * Each constant has:
 * - code: Unique identifier for the error.
 * - message: Human-readable description for frontend display.
 * 
 * Usage:
 * - Provides consistent error responses to the frontend.
 * - Helps in tracking and handling specific errors programmatically.
 */

public enum ErrorCodeEnum {

	GENERIC_ERROR("2000", "Something went wrong, please try again!"),
	INVALID_REQUEST("2001", "Invalid request data as it is null"), 
	RESOURCE_NOT_FOUND("2003", "Invalid URL. Please check and try again."),

	DUPLICATE_ORGANIZER_EMAIL("2007", "Organizer email already exists."),

	ORGANIZER_NOT_FOUND("2009", "Organizer not found with the provided organizer code."),
	QUERY_PARAMETER_INVALID("2010", "Invalid query parameter provided.");





	private final String code;
	private final String message;

	ErrorCodeEnum(String code, String message) {
		this.code = code;
		this.message = message;
	}

	public String getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}

}
