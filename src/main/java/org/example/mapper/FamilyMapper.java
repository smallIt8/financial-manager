package org.example.mapper;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.FamilyDto;
import org.example.model.entity.Family;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class FamilyMapper {

	private final PersonMapper personMapper;

	public List<FamilyDto> mapEntityToDtoList(List<Family> families) {
		return families.stream()
					   .map(this::mapEntityToDto)
					   .toList();
	}

	public FamilyDto mapEntityToDto(Family family) {
		return FamilyDto.builder()
						.familyId(family.getFamilyId())
						.familyName(family.getFamilyName())
						.creatorDto(personMapper.mapEntityToDto(family.getCreator()))
						.membersDto(personMapper.mapEntityToDtoList(family.getMembers()))
						.build();
	}

	public FamilyDto mapEntityToDtoLight(Family family) {
		return FamilyDto.builder()
						.familyId(family.getFamilyId())
						.familyName(family.getFamilyName())
						.creatorDto(personMapper.mapEntityToDtoLight(family.getCreator()))
						.build();
	}

	public List<Family> mapDtoToEntityList(List<FamilyDto> familiesDto) {
		return familiesDto.stream()
						  .map(this::mapDtoToEntity)
						  .toList();
	}

	public Family mapDtoToEntity(FamilyDto familyDto) {
		return Family.builder()
					 .familyId(familyDto.getFamilyId())
					 .familyName(familyDto.getFamilyName())
					 .creator(personMapper.mapDtoToEntity(familyDto.getCreatorDto()))
					 .members(personMapper.mapDtoToEntityList(familyDto.getMembersDto()))
					 .build();
	}

	public Family mapDtoToEntityLight(FamilyDto familyDto) {
		return Family.builder()
					 .familyId(familyDto.getFamilyId())
					 .build();
	}
}
