package com.organizers.management.entity;


import java.time.LocalDateTime;

import com.organizers.management.enums.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "organizers")


/**
 * Represents an Organizer entity in the system.
 * 
 * This entity maps to the "organizers" table in the database and stores
 * details related to an organizer such as contact information, business type,
 * status, and timestamps for creation and updates.
 * 
 * Fields:
 * - id: Primary key for the organizer (auto-generated).
 * - organizerCode: Unique code identifying the organizer (cannot be null).
 * - name: Name of the organizer (cannot be null).
 * - email: Unique email of the organizer (cannot be null).
 * - phone: Contact phone number of the organizer (cannot be null).
 * - businessType: Type of business the organizer is involved in (optional).
 * - status: Current status of the organizer (enum) (cannot be null).
 * - createdAt: Timestamp when the organizer was created (cannot be null).
 * - updatedAt: Timestamp when the organizer was last updated (cannot be null).
 * 
 * Notes:
 * - The status field is an Enum and stored as a String in the database.
 * - The createdAt and updatedAt fields should be managed by the application/service layer.
 */

public class Organizer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(unique = true, nullable = false)
	private String organizerCode;

	@Column(nullable = false)
	private String name;

	@Column(unique = true, nullable = false)
	private String email;

	@Column(nullable = false)
	private String phone;

	private String businessType;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Status status;

	@Column(nullable = false)
	private LocalDateTime createdAt;

	@Column(nullable = false)
	private LocalDateTime updatedAt;


}
