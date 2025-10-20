package org.example.mapper;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.CategoryDto;
import org.example.model.entity.Category;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class CategoryMapper {

	private final PersonMapper personMapper;

	public List<CategoryDto> mapEntityToDtoList(List<Category> categories) {
		return categories.stream()
				.map(this::mapEntityToDto)
				.toList();
	}

	public CategoryDto mapEntityToDto(Category category) {
		return CategoryDto.builder()
				.categoryId(category.getCategoryId())
				.categoryName(category.getCategoryName())
				.type(category.getType())
				.creatorDto(personMapper.mapEntityToDtoLight(category.getCreator()))
				.build();
	}

	public CategoryDto mapEntityToDtoLight(Category category) {
		return CategoryDto.builder()
				.categoryId(category.getCategoryId())
				.categoryName(category.getCategoryName())
				.build();
	}

	public List<Category> mapDtoToEntityList(List<CategoryDto> categoriesDto) {
		return categoriesDto.stream()
				.map(this::mapDtoToEntity)
				.toList();
	}

	public Category mapDtoToEntity(CategoryDto categoryDto) {
		return Category.builder()
				.categoryId(categoryDto.getCategoryId())
				.categoryName(categoryDto.getCategoryName())
				.type(categoryDto.getType())
				.creator(personMapper.mapDtoToEntityLight(categoryDto.getCreatorDto()))
				.build();
	}

	public Category mapDtoToEntityLight(CategoryDto categoryDto) {
		return Category.builder()
				.categoryId(categoryDto.getCategoryId())
				.build();
	}
}
