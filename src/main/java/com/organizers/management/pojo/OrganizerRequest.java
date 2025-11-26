package com.organizers.management.pojo;

/**
 * Data Transfer Object (DTO) for creating or updating an Organizer.
 * 
 * This class represents the request payload sent from the frontend
 * when registering or updating an organizer in the system.
 * 
 * Fields:
 * - name: Name of the organizer (required).
 * - email: Email of the organizer (required, should be unique).
 * - phone: Contact phone number of the organizer (required).
 * - businessType: Type of business the organizer is involved in (optional).

 */


import lombok.Data;

@Data
public class OrganizerRequest {
	private String name;
	private String email;
	private String phone;
	private String businessType;
}

