package org.example.service;

import org.example.model.dto.FamilyDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Family;

import java.util.List;
import java.util.UUID;

public interface FamilyService extends ComponentService<FamilyDto, Family, PersonDto, UUID> {

	Family findByIdWithoutOwner(UUID familyId);

	List<FamilyDto> findAllFamiliesByCreator(PersonDto currentPersonDto);

	List<PersonDto> findAllMembersExceptCurrent(FamilyDto familyDto, PersonDto currentPersonDto);

	void  addMember(String email, FamilyDto familyDto, PersonDto currentPersonDto);

	void  removeMember(PersonDto membersDto, FamilyDto familyDto, PersonDto currentPersonDto);

	void exitFamily(FamilyDto familyDto, PersonDto currentPersonDto);
}
