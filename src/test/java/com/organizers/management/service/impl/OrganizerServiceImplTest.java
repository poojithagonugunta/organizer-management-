package com.organizers.management.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;

import com.organizers.management.dto.OrganizerDto;
import com.organizers.management.entity.Organizer;
import com.organizers.management.enums.ErrorCodeEnum;
import com.organizers.management.enums.Status;
import com.organizers.management.exception.OrganizerException;
import com.organizers.management.pojo.OrganizerRequest;
import com.organizers.management.pojo.OrganizerResponse;
import com.organizers.management.repository.OrganizerRepository;
import com.organizers.management.service.helper.CreateOrganizerHelper;
import com.organizers.management.service.helper.OrganizerRequestValidator;

/**
 * Service implementation for managing Organizer operations.
 *
 * Responsibilities:
 * - Create new organizers after validating request data.
 * - Fetch organizer details using organizerCode.
 * - Search organizers with pagination and query filters.
 *
 * Workflow:
 * - Validates incoming requests using OrganizerRequestValidator.
 * - Builds DTO objects with CreateOrganizerHelper.
 * - Uses ModelMapper to convert between DTOs, entities, and responses.
 * - Interacts with OrganizerRepository for persistence operations.
 * - Throws OrganizerException for invalid data or missing resources.
 *
 * This class contains only business logic and does not communicate 
 * directly with the controller or database (repository is injected).
 */


public class OrganizerServiceImplTest {

	@Mock
	private OrganizerRequestValidator organizerRequestValidator;

	@Mock
	private CreateOrganizerHelper createOrganizerHelper;

	@Mock
	private ModelMapper modelMapper;

	@Mock
	private OrganizerRepository organizerRepository;

	@InjectMocks
	private OrganizerServiceImpl organizerService;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);
	}


	@Test
	public void testCreateOrganizer_success() {
		// Arrange
		OrganizerRequest request = new OrganizerRequest();
		request.setName("Test Org");
		request.setEmail("test@example.com");
		request.setPhone("9876543210");
		request.setBusinessType("Event");

		OrganizerDto dto = new OrganizerDto();
		dto.setName(request.getName());
		dto.setEmail(request.getEmail());
		dto.setPhone(request.getPhone());
		dto.setBusinessType(request.getBusinessType());
		dto.setOrganizerCode("ORG00001");
		dto.setStatus(Status.ACTIVE);

		Organizer entity = new Organizer();
		Organizer savedEntity = new Organizer();
		savedEntity.setId(1L);
		savedEntity.setOrganizerCode("ORG00001");

		OrganizerResponse response = new OrganizerResponse();
		response.setOrganizerCode("ORG00001");
		response.setMessage("Organizer created successfully");


		doNothing().when(organizerRequestValidator).validateOrganizerData(request);
		when(createOrganizerHelper.buildOrganizerDto(request)).thenReturn(dto);
		when(modelMapper.map(dto, Organizer.class)).thenReturn(entity);
		when(organizerRepository.save(entity)).thenReturn(savedEntity);
		when(modelMapper.map(savedEntity, OrganizerResponse.class)).thenReturn(response);


		OrganizerResponse result = organizerService.createOrganizer(request);


		assertNotNull(result);
		assertEquals("ORG00001", result.getOrganizerCode());
		assertEquals("Organizer created successfully", result.getMessage());
	}


	@Test
	public void testGetOrganizerByOrganizerId_success() {

		String id = "ORG00001";
		Organizer organizer = new Organizer();
		organizer.setOrganizerCode(id);

		OrganizerResponse response = new OrganizerResponse();
		response.setOrganizerCode(id);

		when(organizerRepository.findByOrganizerCode(id)).thenReturn(Optional.of(organizer));
		when(modelMapper.map(organizer, OrganizerResponse.class)).thenReturn(response);


		OrganizerResponse result = organizerService.getOrganizerByOrganizerId(id);


		assertNotNull(result);
		assertEquals(id, result.getOrganizerCode());
	}

	@Test
	public void testGetOrganizerByOrganizerId_notFound() {

		String id = "ORG00001";
		when(organizerRepository.findByOrganizerCode(id)).thenReturn(Optional.empty());


		OrganizerException ex = assertThrows(OrganizerException.class, () ->
		organizerService.getOrganizerByOrganizerId(id)
				);

		assertEquals(HttpStatus.NOT_FOUND, ex.getHhtpStatus());
		assertEquals(ErrorCodeEnum.ORGANIZER_NOT_FOUND.getCode(), ex.getErrorCode());
	}


	@Test
	public void testSearchOrganizers_success() {

		String query = "Test";
		int page = 0;
		int size = 2;

		Organizer org1 = new Organizer();
		org1.setOrganizerCode("ORG00001");
		Organizer org2 = new Organizer();
		org2.setOrganizerCode("ORG00002");

		List<Organizer> organizers = List.of(org1, org2);
		Page<Organizer> organizerPage = new PageImpl<>(organizers);

		OrganizerResponse resp1 = new OrganizerResponse();
		resp1.setOrganizerCode("ORG00001");
		OrganizerResponse resp2 = new OrganizerResponse();
		resp2.setOrganizerCode("ORG00002");

		when(organizerRepository.search(eq(query), any(Pageable.class))).thenReturn(organizerPage);
		doNothing().when(organizerRequestValidator).validateSearchQuery(query);
		when(modelMapper.map(org1, OrganizerResponse.class)).thenReturn(resp1);
		when(modelMapper.map(org2, OrganizerResponse.class)).thenReturn(resp2);


		List<OrganizerResponse> result = organizerService.searchOrganizers(query, page, size);

		assertNotNull(result);
		assertEquals(2, result.size());
		assertEquals("ORG00001", result.get(0).getOrganizerCode());
		assertEquals("ORG00002", result.get(1).getOrganizerCode());
	}

	@Test
	public void testSearchOrganizers_invalidQuery() {

		String query = " ";
		doThrow(new OrganizerException(
				ErrorCodeEnum.QUERY_PARAMETER_INVALID.getCode(),
				ErrorCodeEnum.QUERY_PARAMETER_INVALID.getMessage(),
				HttpStatus.BAD_REQUEST
				)).when(organizerRequestValidator).validateSearchQuery(query);


		OrganizerException ex = assertThrows(OrganizerException.class, () ->
		organizerService.searchOrganizers(query, 0, 5)
				);

		assertEquals(ErrorCodeEnum.QUERY_PARAMETER_INVALID.getCode(), ex.getErrorCode());
	}
}

