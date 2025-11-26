package com.organizers.management.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import com.organizers.management.constants.Constant;
import com.organizers.management.dto.OrganizerDto;
import com.organizers.management.entity.Organizer;
import com.organizers.management.enums.ErrorCodeEnum;
import com.organizers.management.exception.OrganizerException;
import com.organizers.management.pojo.OrganizerRequest;
import com.organizers.management.pojo.OrganizerResponse;
import com.organizers.management.repository.OrganizerRepository;
import com.organizers.management.service.helper.CreateOrganizerHelper;
import com.organizers.management.service.helper.OrganizerRequestValidator;
import com.organizers.management.service.interfaces.OrganizerService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor


/**
 * Service implementation for managing organizers.
 * 
 * Responsibilities:
 * - Handles business logic for creating, fetching, and searching organizers.
 * - Validates requests using OrganizerRequestValidator.
 * - Builds OrganizerDto objects via CreateOrganizerHelper.
 * - Maps between DTOs, entities, and response objects using ModelMapper.
 * - Persists and retrieves Organizer entities via OrganizerRepository.
 * - Provides logging for tracing operations.
 */

public class OrganizerServiceImpl implements OrganizerService {


	private final OrganizerRequestValidator organizerRequestValidator;

	private final CreateOrganizerHelper createOrganizerHelper;

	private final ModelMapper modelMapper;

	private final OrganizerRepository organizerRepository;

	/**
	 * Creates a new organizer.
	 * Validates the request, maps DTO to entity, saves it in the database,
	 * and returns a response with a success message.
	 *
	 * @param organizerRequest the organizer request data
	 * @return OrganizerResponse containing the saved organizer details
	 */

	@Override
	public OrganizerResponse createOrganizer(OrganizerRequest organizerRequest) {
		log.info("Creating new organizer in service Impl with organizerRequestDto: {}"
				, organizerRequest);
		// Validate organizer request data
		organizerRequestValidator.validateOrganizerData(organizerRequest);
		log.info("Organizer data validated successfully.");
		OrganizerDto organizerDto = createOrganizerHelper
				.buildOrganizerDto(organizerRequest);
		log.info("OrganizerDto built successfully: {}", organizerDto);

		Organizer entity = modelMapper.map(organizerDto, Organizer.class);
		log.info("Mapped Organizer entity successfully: {}", entity);

		Organizer savedOrganizer=organizerRepository.save(entity);

		log.info("Organizer entity saved successfully to the database.");

		OrganizerResponse response = modelMapper.map(
				savedOrganizer, OrganizerResponse.class);
		response.setMessage(Constant.ORGANIZER_CREATED_SUCCESSFULLY);

		log.info("OrganizerResponse prepared successfully: {}", response);

		return response;

	}


	/**
	 * Fetches an organizer by its unique organizer code.
	 * Throws OrganizerException if the organizer is not found.
	 *
	 * @param id the unique organizer code
	 * @return OrganizerResponse containing the organizer details
	 */
	@Override
	public OrganizerResponse getOrganizerByOrganizerId(String id) {
		log.info("Fetching organizer by ID in Service impl with organizer id: {}", id);

		Organizer fetchedOrganizer=organizerRepository.findByOrganizerCode(id).orElseThrow(()->{
			log.error("Organizer with id: {} not found.", id);
			throw new OrganizerException(
					ErrorCodeEnum.ORGANIZER_NOT_FOUND.getCode(),
					ErrorCodeEnum.ORGANIZER_NOT_FOUND.getMessage(),
					HttpStatus.NOT_FOUND
					);
		});

		log.info("Organizer fetched successfully: {}", fetchedOrganizer);

		OrganizerResponse response = modelMapper.map(
				fetchedOrganizer, OrganizerResponse.class);

		log.info("OrganizerResponse prepared successfully: {}", response);

		return response;

	}

	/**
	 * Searches organizers based on a query string with pagination support.
	 * Validates the search query and returns a paginated list of OrganizerResponse.
	 *
	 * @param query the search query string
	 * @param page the page number (0-based)
	 * @param size the page size
	 * @return List of OrganizerResponse matching the search criteria
	 */
	@Override
	public List<OrganizerResponse> searchOrganizers( String query, int page, int size) {
		log.info("Searching organizers with query: {}, page: {}, size: {}", query, page, size);
		organizerRequestValidator.validateSearchQuery(query);
		log.info("Search query validated successfully.");
		Pageable pageable = PageRequest.of(page, size);


		Page<Organizer> organizerPage = organizerRepository.search(query, pageable);

		return organizerPage.stream()
				.map(o -> modelMapper.map(o,OrganizerResponse.class))
				.toList();

	}

}
