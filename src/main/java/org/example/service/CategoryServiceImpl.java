package org.example.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.CategoryMapper;
import org.example.mapper.PersonMapper;
import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Category;
import org.example.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.util.ValidationDtoUtil.validateAnnotation;
import static org.example.util.constant.ErrorMessageConstant.ERROR_ACCESS_CATEGORY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_CATEGORY_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;
	private final CategoryMapper categoryMapper;
	private final PersonMapper personMapper;

	@Transactional
	@Override
	public void save(CategoryDto categoryDto) {
		log.debug("Добавление новой категории пользователя с ID: '{}'", categoryDto.getCreatorDto().getPersonId());
		var inputCategory = buildCategory(categoryDto);

		final var category = categoryMapper.mapDtoToEntity(inputCategory);
		log.debug("Создана подготовленная модель добавляемой категории '{}' пользователя: '{}'",
				  category.getCategoryName(),
				  category.getCreator().getPersonId());
		try {
			categoryRepository.save(category);
			log.info("Категория с ID: '{}' успешно создана для пользователя c ID: '{}'",
					 category.getCategoryId(),
					 category.getCreator().getPersonId());
		} catch (RuntimeException e) {
			log.error("Ошибка при создании категории: '{}'", e.getMessage(), e);
			throw e;
		}
	}

	private CategoryDto buildCategory(CategoryDto categoryDto) {
		var violations = validateAnnotation(categoryDto);

		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		return CategoryDto.builder()
				.categoryId(UUID.randomUUID())
				.categoryName(categoryDto.getCategoryName())
				.type(categoryDto.getType())
				.creatorDto(categoryDto.getCreatorDto())
				.build();
	}

	@Transactional(readOnly = true)
	@Override
	public Optional<Category> findById(UUID categoryId, UUID currentPersonId) {
		log.debug("Получение данных категории по ID: '{}'", categoryId);
		try {
			Optional<Category> categoryOpt = categoryRepository.findById(categoryId);
			if (categoryOpt.isEmpty()) {
				log.warn("Категория с ID: '{}' не найдена", categoryId);
				throw new IllegalArgumentException(NOT_FOUND_CATEGORY_MESSAGE);
			}
			if (!categoryOpt.get().getCreator().getPersonId().equals(currentPersonId)) {
				log.warn("Категория с ID: '{}' не принадлежит пользователю с ID: '{}'", categoryId, currentPersonId);
				throw new SecurityException(ERROR_ACCESS_CATEGORY_MESSAGE);
			}
			log.info("Данные категории с ID: '{}' успешно получены", categoryId);
			return categoryOpt;
		} catch (RuntimeException e) {
			log.error("Ошибка при получении данных категории по ID '{}': '{}'", categoryId, e.getMessage(), e);
			throw e;
		}
	}

	@Transactional(readOnly = true)
	@Override
	public List<CategoryDto> findAll(PersonDto currentPersonDto) {
		log.debug("Получение списка категорий пользователя с ID: '{}'", currentPersonDto.getPersonId());
		try {
			List<Category> categories = categoryRepository.findAllByCreatorPersonId(currentPersonDto.getPersonId());
			if (categories.isEmpty()) {
				log.debug("Список категорий пользователя с ID '{}' пуст", currentPersonDto.getPersonId());
				throw new IllegalArgumentException(EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE);
			}
			log.info("Получено '{}' категорий пользователя с ID '{}':", categories.size(), currentPersonDto.getPersonId());
			return categoryMapper.mapEntityToDtoList(categories);
		} catch (RuntimeException e) {
			log.error("Ошибка при получении списка категорий пользователя '{}': '{}'",
					  currentPersonDto.getPersonId(),
					  e.getMessage(), e);
			throw e;
		}
	}

	@Transactional
	@Override
	public Optional<CategoryDto> update(CategoryDto categoryDto, PersonDto currentPersonDto) {
		final var category = categoryMapper.mapDtoToEntity(categoryDto);
		final var person = personMapper.mapDtoToEntity(currentPersonDto);

		log.debug("Обновление категории с ID: '{}' пользователя с ID: '{}'", category.getCategoryId(), person.getPersonId());
		Optional<Category> categoryOpt = findById(category.getCategoryId(), person.getPersonId());
		if (categoryOpt.isEmpty()) {
			log.warn("Не удалось обновить категорию с ID '{}' - категория не найдена", category.getCategoryId());
			throw new IllegalArgumentException(NOT_FOUND_CATEGORY_MESSAGE);
		}

		var categoryUpdate = categoryOpt.get();
		log.debug("Обновление данных категории с ID: '{}' пользователя с ID: '{}'",
				  categoryUpdate.getCategoryId(),
				  person.getPersonId());

		validateAnnotation(categoryDto);
		categoryUpdate.setCategoryName(category.getCategoryName());

		log.debug("Создана подготовленная модель обновляемой категории с ID: '{}'", categoryUpdate.getCategoryId());
		try {
			categoryRepository.save(categoryUpdate);
			log.info("Категория с ID '{}' успешно обновлена", categoryUpdate.getCategoryId());
			return Optional.of(categoryMapper.mapEntityToDto(categoryUpdate));
		} catch (RuntimeException e) {
			log.error("Ошибка при обновлении категории по ID '{}': '{}'", categoryUpdate.getCategoryId(), e.getMessage(), e);
			throw e;
		}
	}

	@Transactional
	@Override
	public void delete(CategoryDto categoryDto, PersonDto currentPersonDto) {
		final var category = categoryMapper.mapDtoToEntityLight(categoryDto);
		final var person = personMapper.mapDtoToEntity(currentPersonDto);

		log.debug("Удаление категории с ID: '{}' пользователя с ID: '{}'", category.getCategoryId(), person.getPersonId());
		Optional<Category> categoryOpt = findById(category.getCategoryId(), person.getPersonId());
		if (categoryOpt.isEmpty()) {
			log.warn("Не удалось удалить категорию с ID '{}' - категория не найдена", category.getCategoryId());
			throw new IllegalArgumentException(NOT_FOUND_CATEGORY_MESSAGE);
		}

		var categoryToDelete = categoryOpt.get();
		try {
			categoryRepository.delete(categoryToDelete);
			log.info("Данные категории с ID '{}' удалены", categoryToDelete.getCategoryId());
		} catch (RuntimeException e) {
			log.error("Ошибка при удалении данных категории с ID '{}': '{}'",
					  categoryToDelete.getCategoryId(),
					  e.getMessage(), e);
			throw e;
		}
	}
}
