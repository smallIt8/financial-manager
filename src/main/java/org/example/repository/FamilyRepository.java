package org.example.repository;

import org.example.model.entity.Family;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FamilyRepository extends JpaRepository<Family, UUID> {

	@EntityGraph(attributePaths = "members")
	List<Family> findFamiliesByCreatorPersonId(UUID currentPersonId);

	@EntityGraph(attributePaths = "members")
	List<Family> findFamiliesByMembersPersonId(UUID currentPersonId);

	boolean existsByFamilyNameIgnoreCaseAndCreatorPersonId(String familyName, UUID personId);

	boolean existsByFamilyNameIgnoreCaseAndCreatorPersonIdAndFamilyIdNot(String familyName,
																		 UUID creatorId,
																		 UUID excludeFamilyId);
}
