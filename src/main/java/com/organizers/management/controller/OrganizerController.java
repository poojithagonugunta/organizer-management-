package com.organizers.management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.organizers.management.pojo.OrganizerRequest;
import com.organizers.management.pojo.OrganizerResponse;
import com.organizers.management.service.interfaces.OrganizerService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/organizers")
@Slf4j
@RequiredArgsConstructor

/**
 * REST Controller for managing organizers.
 * This controller provides APIs to:
 * - Create a new organizer
 * - Fetch organizer details by ID
 * - Search organizers with pagination support
 */
public class OrganizerController {

	private final OrganizerService organizerService;

	/**
	 * 1. Create a new organizer.
	 * @param organizerRequestDto the organizer details in request body
	 * @return ResponseEntity containing the created OrganizerResponse with HTTP status 201 (CREATED)
	 */
	@PostMapping
	public ResponseEntity<OrganizerResponse> createOrganizer(@RequestBody OrganizerRequest organizerRequestDto) {
		log.info("Creating new organizer...and calling service layer with organizerRequestDto: {}"
				, organizerRequestDto);

		OrganizerResponse response = organizerService.createOrganizer(organizerRequestDto);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}


	/**
	 * 2. Get organizer by ID.
	 * @param id the unique organizer ID from path variable
	 * @return ResponseEntity containing OrganizerResponse for the given ID with HTTP status 200 (OK)
	 */
	@GetMapping("/{id}")

	public ResponseEntity<OrganizerResponse> getOrganizerByOrganizerId(@PathVariable String id) {
		log.info("Fetching organizer by ID...and calling service layer with organizer id: {}", id);
		return ResponseEntity.ok(organizerService.getOrganizerByOrganizerId(id));
	}



	/**
	 * 3. Search organizers with a query string and pagination.
	 * @param q the search query string
	 * @param page the page number (default 0)
	 * @param size the page size (default 10)
	 * @return List of OrganizerResponse matching the search criteria
	 */
	@GetMapping("/search")
	public List<OrganizerResponse> searchOrganizers(@RequestParam String q,

			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size
			) {

		log.info("Searching organizers with query: {}, page: {}, size: {}...and calling service layer"
				, q, page, size);
		return  organizerService.searchOrganizers(q, page, size);
	}
}
