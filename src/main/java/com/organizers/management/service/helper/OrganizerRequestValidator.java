package com.organizers.management.service.helper;



import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.organizers.management.constants.Constant;
import com.organizers.management.enums.ErrorCodeEnum;
import com.organizers.management.exception.OrganizerException;
import com.organizers.management.pojo.OrganizerRequest;
import com.organizers.management.repository.OrganizerRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Service class responsible for validating Organizer-related requests.
 * 
 * Responsibilities:
 * - Validate OrganizerRequest data before processing, ensuring required fields 
 *   (name, email, phone) are present and correct.
 * - Check phone number format and email uniqueness in the database.
 * - Validate search query parameters.
 * - Throws OrganizerException with appropriate error code and HTTP status
 *   if validation fails.
 * 
 * Usage:
 * - Called from the service layer before creating, updating, or searching organizers
 *   to ensure data integrity and provide meaningful error responses to the frontend.
 */


@Service
@Slf4j
@RequiredArgsConstructor
public class OrganizerRequestValidator {

	private final OrganizerRepository organizerRepository;

	public void validateOrganizerData(OrganizerRequest organizerRequest) {

		log.info("Starting validation for OrganizerRequest: {}", organizerRequest);

		List<String> errors = new ArrayList<>();


		if (organizerRequest == null){
			log.error("Validation failed: OrganizerRequest object is null.");
			throw new OrganizerException(
					ErrorCodeEnum.INVALID_REQUEST.getCode(),
					ErrorCodeEnum.INVALID_REQUEST.getMessage(),
					HttpStatus.BAD_REQUEST
					);
		}


		if (organizerRequest.getName() == null || organizerRequest.getName().isEmpty()) {
			log.warn("Organizer name is missing.");
			errors.add(Constant.ORGANIZER_NAME_MISSING);
		}


		if (organizerRequest.getEmail() == null || organizerRequest.getEmail().isEmpty()) {
			log.warn("Organizer email is missing.");
			errors.add(Constant.ORGANIZER_EMAIL_MISSING);
		}


		if (organizerRequest.getPhone() == null || organizerRequest.getPhone().isEmpty()) {
			log.warn("Organizer phone number is missing.");
			errors.add(Constant.ORGANIZER_PHONE_MISSING);
		} else {

			if (!organizerRequest.getPhone().matches("^[0-9]+$")) {
				log.warn("Phone contains non-numeric characters: {}", organizerRequest.getPhone());
				errors.add(Constant.PHONE_ONLY_NUMBERS);
			}

			if (!organizerRequest.getPhone().matches("\\d{10}")) {
				log.warn("Phone number is not 10 digits: {}", organizerRequest.getPhone());
				errors.add(Constant.PHONE_INVALID);
			}
		}


		if (!errors.isEmpty()) {
			log.error("Input validation failed: {}", errors);
			throw new OrganizerException(
					ErrorCodeEnum.INVALID_REQUEST.getCode(),
					String.join(", ", errors),
					HttpStatus.BAD_REQUEST
					);
		}


		log.info("Checking for duplicate email: {}", organizerRequest.getEmail());
		if (organizerRepository.existsByEmail(organizerRequest.getEmail())) {
			log.error("Duplicate email found: {}", organizerRequest.getEmail());
			throw new OrganizerException(
					ErrorCodeEnum.DUPLICATE_ORGANIZER_EMAIL.getCode(),
					ErrorCodeEnum.DUPLICATE_ORGANIZER_EMAIL.getMessage(),
					HttpStatus.CONFLICT
					);
		}

		log.info("OrganizerRequest validation completed successfully.");
	}



	public void validateSearchQuery(String query) {
		if(query == null || query.trim().isEmpty()) {
			log.error("Validation failed: Search query is missing or empty.");
			throw new OrganizerException(ErrorCodeEnum.QUERY_PARAMETER_INVALID.getCode(),
					ErrorCodeEnum.QUERY_PARAMETER_INVALID.getMessage(),
					HttpStatus.BAD_REQUEST);
		}

	}

}
