package org.example.service;

import org.example.model.dto.FamilyDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Family;

import java.util.List;
import java.util.UUID;

public interface FamilyService extends ComponentService<FamilyDto, Family, UUID> {

	Family findByIdWithoutCheckingOwner(UUID familyId);

	List<FamilyDto> findAllFamiliesByJoinedMember();

	List<PersonDto> findAllMembersExceptCurrent(UUID familyId);

	void  addMember(String email, FamilyDto familyDto);

	void  removeMember(UUID membersId, UUID familyId);

	void exitFamily(FamilyDto familyDto);
}
