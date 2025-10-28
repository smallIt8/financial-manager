package org.example.service;

import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Category;
import org.example.model.entity.CategoryType;

import java.util.List;
import java.util.UUID;

public interface CategoryService extends ComponentService<CategoryDto, Category, PersonDto, UUID> {

	List<CategoryDto> findAllByCreatorAndExpenseType(PersonDto currentPersonDto);

	List<CategoryDto> findAllByCreatorAndType(PersonDto currentPersonDto, CategoryType type);
}
