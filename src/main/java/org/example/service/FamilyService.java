package org.example.service;

import org.example.model.dto.FamilyDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Family;

import java.util.List;
import java.util.UUID;

public interface FamilyService extends ComponentService<FamilyDto, Family, PersonDto, UUID> {

	List<FamilyDto> findAllByCreatorFamily(PersonDto currentPersonDto);

	boolean addMember(String email, PersonDto currentPersonDto);

	boolean exitFamily(PersonDto currentPersonDto);
}
