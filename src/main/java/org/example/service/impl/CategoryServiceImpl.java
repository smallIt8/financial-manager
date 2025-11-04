package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exception.EntityIllegalArgumentException;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.mapper.CategoryMapper;
import org.example.model.dto.CategoryDto;
import org.example.model.entity.Category;
import org.example.model.entity.CategoryType;
import org.example.repository.CategoryRepository;
import org.example.security.context.SecurityPersonContext;
import org.example.service.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_EXPENSE_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_TYPE_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.ErrorMessageConstant.ERROR_ACCESS_CATEGORY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_CATEGORY_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_DELETE_CATEGORY_USED_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;
	private final CategoryMapper categoryMapper;
	private final SecurityPersonContext securityPersonContext;

	@Transactional
	@Override
	public CategoryDto save(CategoryDto categoryDto) {
		final var categoryEntity = categoryMapper.mapDtoToEntity(buildCategory(categoryDto));
		categoryRepository.save(categoryEntity);
		return categoryMapper.mapEntityToDto(categoryEntity);
	}

	private CategoryDto buildCategory(CategoryDto categoryDto) {
		var currentPersonDto = securityPersonContext.getCurrentPerson();
		return CategoryDto.builder()
						  .categoryId(UUID.randomUUID())
						  .categoryName(categoryDto.getCategoryName())
						  .type(categoryDto.getType())
						  .creatorDto(currentPersonDto)
						  .build();
	}

	@Transactional(readOnly = true)
	@Override
	public Category findById(UUID categoryId) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var categoryEntity = categoryRepository.findById(categoryId)
											   .orElseThrow(() -> new EntityNotFoundException(
													   String.format(NOT_FOUND_CATEGORY_MESSAGE, categoryId)));
		if (!categoryEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new EntitySecurityException(
					String.format(ERROR_ACCESS_CATEGORY_MESSAGE, categoryId, currentPersonId));
		}
		return categoryEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public List<CategoryDto> findAll() {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var categories = categoryRepository.findAllByCreatorPersonId(currentPersonId);
		if (categories.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE, currentPersonId));
		}
		log.debug("Найдено '{}' категорий для пользователя с ID: '{}'", categories.size(), currentPersonId);
		return categoryMapper.mapEntityToDtoList(categories);
	}

	@Transactional(readOnly = true)
	@Override
	public List<CategoryDto> findAllByCreatorAndExpenseType() {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var expenseType = CategoryType.EXPENSE;
		var categories = categoryRepository.findAllByCreatorPersonIdAndType(currentPersonId, expenseType);
		if (categories.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_EXPENSE_CATEGORY_BY_PERSON_MESSAGE, currentPersonId));
		}
		log.debug("Найдено '{}' расходных категорий для пользователя с ID: '{}'", categories.size(), currentPersonId);
		return categoryMapper.mapEntityToDtoList(categories);
	}

	@Transactional(readOnly = true)
	@Override
	public List<CategoryDto> findAllByCreatorAndType(CategoryType type) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var categories = categoryRepository.findAllByCreatorPersonIdAndType(currentPersonId, type);
		if (categories.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_TYPE_CATEGORY_BY_PERSON_MESSAGE, type, currentPersonId));
		}
		log.debug("Найдено '{}' категорий по типу '{}' для пользователя с ID: '{}'",
				  categories.size(),
				  type.getTypeName(),
				  currentPersonId);
		return categoryMapper.mapEntityToDtoList(categories);
	}

	@Transactional
	@Override
	public Optional<CategoryDto> update(CategoryDto categoryDto) {
		var categoryUpdate = categoryMapper.mapDtoToEntity(buildCategoryToUpdate(categoryDto));
		categoryRepository.save(categoryUpdate);
		return Optional.of(categoryMapper.mapEntityToDto(categoryUpdate));
	}

	@Transactional(readOnly = true)
	protected CategoryDto buildCategoryToUpdate(CategoryDto categoryDto) {
		var categoryUpdate = categoryMapper.mapEntityToDto(findById(categoryDto.getCategoryId()));
		categoryUpdate.setCategoryName(categoryDto.getCategoryName());
		return categoryUpdate;
	}

	@Transactional
	@Override
	public void delete(CategoryDto categoryDto) {
		var categoryToDelete = findById(categoryDto.getCategoryId());
		try {
			categoryRepository.deleteById(categoryToDelete.getCategoryId());
			log.debug("Удалена категория с ID: '{}' пользователя c ID: '{}'",
					 categoryToDelete.getCategoryId(),
					 categoryToDelete.getCreator().getPersonId());
		} catch (RuntimeException e) {
			throw new EntityIllegalArgumentException(
					String.format(WARNING_DELETE_CATEGORY_USED_MESSAGE, categoryToDelete.getCategoryId()));
		}
	}
}
