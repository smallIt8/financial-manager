package org.example.mapper;

import org.example.model.dto.FamilyDto;
import org.example.model.entity.Family;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PersonMapper.class})
public interface FamilyMapper {

	List<FamilyDto> mapEntityToDtoList(List<Family> families);

	@Mapping(source = "creator", target = "creatorDto")
	@Mapping(source = "members", target = "membersDto")
	FamilyDto mapEntityToDto(Family family);

	@Named("mapEntityToDtoLight")
	@Mapping(source = "creator", target = "creatorDto", qualifiedByName = "mapEntityToDtoLight")
	@Mapping(target = "membersDto", ignore = true)
	FamilyDto mapEntityToDtoLight(Family family);

	@Mapping(source = "creatorDto", target = "creator")
	@Mapping(source = "membersDto", target = "members")
	Family mapDtoToEntity(FamilyDto familyDto);

	@Named("mapDtoToEntityLight")
	@Mapping(target = "creator", ignore = true)
	@Mapping(target = "members", ignore = true)
	@Mapping(target = "familyName", ignore = true)
	Family mapDtoToEntityLight(FamilyDto familyDto);
}
