package org.example.service;

import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Category;

import java.util.UUID;

public interface CategoryService extends ComponentService<CategoryDto, Category, PersonDto, UUID> {
}
