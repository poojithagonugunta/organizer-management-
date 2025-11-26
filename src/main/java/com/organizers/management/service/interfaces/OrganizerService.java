package com.organizers.management.service.interfaces;

import java.util.List;

import com.organizers.management.pojo.OrganizerRequest;
import com.organizers.management.pojo.OrganizerResponse;

public interface OrganizerService {

	public OrganizerResponse createOrganizer(OrganizerRequest organizerRequestDto);

	public OrganizerResponse getOrganizerByOrganizerId(String id);

	public List<OrganizerResponse> searchOrganizers(String q, int page, int size);

}
