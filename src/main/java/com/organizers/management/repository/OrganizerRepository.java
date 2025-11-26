package com.organizers.management.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.organizers.management.entity.Organizer;

@Repository
public interface OrganizerRepository extends JpaRepository<Organizer,Long> {

	boolean existsByEmail(String email);

	@Query(value = "SELECT MAX(organizer_code) FROM organizers", nativeQuery = true)
	String findMaxOrganizerCodeNative();

	Optional<Organizer> findByOrganizerCode(String organizerCode);

	@Query("SELECT o FROM Organizer o WHERE " +
			"LOWER(o.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
			"LOWER(o.email) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
			"o.phone LIKE CONCAT('%', :query, '%')")
	Page<Organizer> search(@Param("query") String query, Pageable pageable);

}
