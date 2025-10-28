package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.mapper.CategoryMapper;
import org.example.mapper.PersonMapper;
import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Category;
import org.example.model.entity.CategoryType;
import org.example.repository.CategoryRepository;
import org.example.service.CategoryService;
import org.example.validator.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.util.ValidationDtoUtil.validateAnnotation;
import static org.example.util.constant.ErrorMessageConstant.ERROR_ACCESS_CATEGORY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_EXPENSE_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_TYPE_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_CATEGORY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.WARNING_DELETE_CATEGORY_USED_MESSAGE;

@RequiredArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;
	private final CategoryMapper categoryMapper;
	private final PersonMapper personMapper;
	private final Validator<CategoryDto> validator;

	@Transactional
	@Override
	public CategoryDto save(CategoryDto categoryDto) {
		final var categoryEntity = categoryMapper.mapDtoToEntity(buildCategory(categoryDto));
		categoryRepository.save(categoryEntity);
		return categoryMapper.mapEntityToDto(categoryEntity);
	}

	private CategoryDto buildCategory(CategoryDto categoryDto) {
		var violations = validateAnnotation(categoryDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(categoryDto);
		return CategoryDto.builder()
						  .categoryId(UUID.randomUUID())
						  .categoryName(categoryDto.getCategoryName())
						  .type(categoryDto.getType())
						  .creatorDto(categoryDto.getCreatorDto())
						  .build();
	}

	@Transactional(readOnly = true)
	@Override
	public Category findById(UUID categoryId, UUID currentPersonId) {
		var categoryEntity = categoryRepository.findById(categoryId)
											   .orElseThrow(() -> new EntityNotFoundException(
													   String.format(NOT_FOUND_CATEGORY_MESSAGE, categoryId)));
		if (!categoryEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new SecurityException(String.format(ERROR_ACCESS_CATEGORY_MESSAGE, categoryId, currentPersonId));
		}
		return categoryEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public List<CategoryDto> findAll(PersonDto currentPersonDto) {
		var categories = categoryRepository.findAllByCreatorPersonId(currentPersonDto.getPersonId());
		if (categories.isEmpty()) {
			throw new IllegalArgumentException(
					String.format(EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE, currentPersonDto.getPersonId()));
		}
		return categoryMapper.mapEntityToDtoList(categories);
	}

	@Transactional(readOnly = true)
	@Override
	public List<CategoryDto> findAllByCreatorAndExpenseType(PersonDto currentPersonDto) {
		var expenseType = CategoryType.EXPENSE;
		var categories = categoryRepository.findAllByCreatorPersonIdAndType(currentPersonDto.getPersonId(),
																			expenseType);
		if (categories.isEmpty()) {
			throw new IllegalArgumentException(
					String.format(EMPTY_LIST_EXPENSE_CATEGORY_BY_PERSON_MESSAGE, currentPersonDto.getPersonId()));
		}
		return categoryMapper.mapEntityToDtoList(categories);
	}

	@Transactional(readOnly = true)
	@Override
	public List<CategoryDto> findAllByCreatorAndType(PersonDto currentPersonDto, CategoryType type) {
		var categories = categoryRepository.findAllByCreatorPersonIdAndType(
				currentPersonDto.getPersonId(),
				type
		);
		if (categories.isEmpty()) {
			throw new IllegalArgumentException(
					String.format(EMPTY_LIST_TYPE_CATEGORY_BY_PERSON_MESSAGE, type, currentPersonDto.getPersonId()));
		}
		return categoryMapper.mapEntityToDtoList(categories);
	}

	@Transactional
	@Override
	public Optional<CategoryDto> update(CategoryDto categoryDto, PersonDto currentPersonDto) {
		var categoryUpdate = categoryMapper.mapDtoToEntity(updateBuildCategory(categoryDto, currentPersonDto));
		categoryRepository.save(categoryUpdate);
		return Optional.of(categoryMapper.mapEntityToDto(categoryUpdate));
	}

	@Transactional(readOnly = true)
	protected CategoryDto updateBuildCategory(CategoryDto categoryDto, PersonDto currentPersonDto) {
		var categoryUpdate = categoryMapper.mapEntityToDto(
				findById(categoryDto.getCategoryId(), currentPersonDto.getPersonId())
		);
		var violations = validateAnnotation(categoryDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(categoryDto);
		categoryUpdate.setCategoryName(categoryDto.getCategoryName());
		return categoryUpdate;
	}

	@Transactional
	@Override
	public void delete(CategoryDto categoryDto, PersonDto currentPersonDto) {
		var categoryToDelete = findById(
				categoryMapper.mapDtoToEntityLight(categoryDto).getCategoryId(),
				personMapper.mapDtoToEntityLight(currentPersonDto).getPersonId()
		);
		try {
			categoryRepository.delete(categoryToDelete);
		} catch (RuntimeException e) {
			throw new IllegalStateException(String.format(WARNING_DELETE_CATEGORY_USED_MESSAGE, categoryToDelete.getCategoryId()));
		}
	}
}
