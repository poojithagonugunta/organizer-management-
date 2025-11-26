package com.organizers.management.pojo;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.organizers.management.enums.Status;

import lombok.Data;

/**
 * DTO representing the response sent to the frontend for Organizer operations.
 * 
 * Contains organizer details and an optional message. Null fields are excluded 
 * from JSON responses.
 * 
 * Fields:
 * - organizerCode, name, email, phone, status, createdAt: Organizer details.
 * - message: Optional success or informational message.
 */


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrganizerResponse {

	private String organizerCode;
	private String name;
	private String email;
	private String phone;
	private Status status;
	private LocalDateTime createdAt;

	private String message;
}