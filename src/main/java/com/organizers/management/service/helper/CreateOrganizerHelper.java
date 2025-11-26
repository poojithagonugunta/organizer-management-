package com.organizers.management.service.helper;


import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.organizers.management.constants.Constant;
import com.organizers.management.dto.OrganizerDto;
import com.organizers.management.enums.Status;
import com.organizers.management.pojo.OrganizerRequest;
import com.organizers.management.repository.OrganizerRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Helper service for creating Organizer data.
 * 
 * Responsibilities:
 * - Build OrganizerDto by combining user-provided fields from OrganizerRequest
 *   and backend-generated fields like organizerCode, status, createdAt, and updatedAt.
 * - Generate a unique organizer code based on the maximum existing code in the database.
 * 
 * Usage:
 * - Called from the service layer to prepare OrganizerDto before saving to the database
 *   or returning to the frontend.
 */


@Service
@Slf4j
@RequiredArgsConstructor
public class CreateOrganizerHelper {


	private final OrganizerRepository organizerRepository;

	public OrganizerDto buildOrganizerDto(OrganizerRequest organizerRequest) {
		LocalDateTime now = LocalDateTime.now();
		OrganizerDto organizerDto = new OrganizerDto();
		organizerDto.setName(organizerRequest.getName());
		organizerDto.setEmail(organizerRequest.getEmail());
		organizerDto.setPhone(organizerRequest.getPhone());
		organizerDto.setBusinessType(organizerRequest.getBusinessType());
		organizerDto.setOrganizerCode(generateOrganizerCode());
		organizerDto.setStatus(Status.ACTIVE);
		organizerDto.setCreatedAt(now);
		organizerDto.setUpdatedAt(now);

		return organizerDto;
	}

	public String generateOrganizerCode() {
		String maxCode = organizerRepository.findMaxOrganizerCodeNative(); 
		int lastNumber = 0;
		if (maxCode != null) {
			lastNumber = Integer.parseInt(maxCode.substring(3)); 
		}
		int newNumber = lastNumber + 1;
		return String.format(Constant.ORG_FORMATE, newNumber);
	}

}
