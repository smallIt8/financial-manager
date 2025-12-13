package org.example.mapper;

import org.example.model.dto.CategoryDto;
import org.example.model.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PersonMapper.class})
public interface CategoryMapper {

	List<CategoryDto> mapEntityToDtoList(List<Category> categories);

	@Mapping(source = "creator", target = "creatorDto", qualifiedByName = "mapEntityToDtoLight")
	CategoryDto mapEntityToDto(Category category);

	@Named("mapEntityToDtoLight")
	@Mapping(target = "type", ignore = true)
	@Mapping(target = "creatorDto", ignore = true)
	CategoryDto mapEntityToDtoLight(Category category);

	@Mapping(source = "creatorDto", target = "creator", qualifiedByName = "mapDtoToEntityLight")
	Category mapDtoToEntity(CategoryDto categoryDto);

	@Named("mapDtoToEntityLight")
	@Mapping(target = "categoryName", ignore = true)
	@Mapping(target = "type", ignore = true)
	@Mapping(target = "creator", ignore = true)
	Category mapDtoToEntityLight(CategoryDto categoryDto);
}
