package org.example.repository;

import org.example.model.entity.Family;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FamilyRepository extends JpaRepository<Family, UUID> {

	List<Family> findAllByCreatorPersonId(UUID currentPersonId);

	List<Family> findAllByMembersPersonId(UUID currentPersonId);
}
