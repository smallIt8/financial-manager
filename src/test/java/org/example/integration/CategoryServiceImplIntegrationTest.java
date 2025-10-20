package org.example.integration;

import lombok.RequiredArgsConstructor;
import org.example.annotation.IT;
import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Category;
import org.example.model.entity.CategoryType;
import org.example.model.entity.Person;
import org.example.repository.CategoryRepository;
import org.example.service.CategoryServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@IT
@Tag("Category")
@Transactional //TODO Перенести в IT
@RequiredArgsConstructor
public class CategoryServiceImplIntegrationTest {

	private final CategoryRepository categoryRepository;
	private final CategoryServiceImpl categoryServiceImpl;

	private static final PersonDto ALEX_DTO = PersonDto.builder()
			.personId(UUID.fromString("11111111-1111-1111-1111-111111111111"))
			.build();
	private static final PersonDto SVETLANA_DTO = PersonDto.builder()
			.personId(UUID.fromString("22222222-2222-2222-2222-222222222222"))
			.build();
	private static final CategoryDto PRODUCTS_DTO = CategoryDto.builder()
			.categoryId(UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"))
			.categoryName("Продукты")
			.type(CategoryType.EXPENSE)
			.creatorDto(ALEX_DTO)
			.build();
	private static final Person ALEX = Person.builder()
			.personId(UUID.fromString("11111111-1111-1111-1111-111111111111"))
			.build();
	private static final Person SVETLANA = Person.builder()
			.personId(UUID.fromString("22222222-2222-2222-2222-222222222222"))
			.build();
	private static final Category PRODUCTS = Category.builder()
			.categoryId(UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"))
			.categoryName("Продукты")
			.type(CategoryType.EXPENSE)
			.creator(ALEX)
			.build();

	@Nested
	@Tag("SaveIT")
	@DisplayName("Test category save functionality IT")
	class SaveTest {

		@Test
		@DisplayName("Should save new category successful IT")
		void saveSuccessfulIT() {
			var testCategoryDto = CategoryDto.builder()
					.categoryName("Sports")
					.type(CategoryType.EXPENSE)
					.creatorDto(ALEX_DTO)
					.build();

			categoryServiceImpl.save(testCategoryDto);

			var result = categoryRepository.findAll()
					.stream()
					.filter(category -> "Sports".equals(category.getCategoryName()))
					.findFirst();
			assertThat(result)
					.isPresent()
					.get()
					.extracting(Category::getCategoryName)
					.isEqualTo(testCategoryDto.getCategoryName());
		}

		@Test
		@DisplayName("Should throw error for invalid category name IT")
		void saveInvalidNameIT() {
			var emptyName = CategoryDto.builder()
					.categoryName(null)
					.type(CategoryType.INCOME)
					.creatorDto(ALEX_DTO)
					.build();

			assertThatThrownBy(() -> categoryServiceImpl.save(emptyName))
					.isInstanceOf(RuntimeException.class);
		}
	}

	@Nested
	@Tag("FindByIdIT")
	@DisplayName("Test category find by ID functionality IT")
	class FindByIdTest {

		@Test
		@DisplayName("Should find category by ID successfully IT")
		void findByIdSuccessfulIT() {
			var result = categoryServiceImpl.findById(PRODUCTS.getCategoryId(), ALEX.getPersonId());
			assertThat(result)
					.isPresent()
					.get()
					.extracting(Category::getCategoryName)
					.isEqualTo(PRODUCTS.getCategoryName());
		}

		@Test
		@DisplayName("Should throw warn if category ID not found IT")
		void findByIdNotFoundIT() {
			assertThatThrownBy(() -> categoryServiceImpl.findById(UUID.randomUUID(), ALEX_DTO.getPersonId()))
					.isInstanceOf(IllegalArgumentException.class);
		}

		@Test
		@DisplayName("Should throw error if category does not belong to user IT")
		void findByIdWrongPersonIT() {
			assertThatThrownBy(() -> categoryServiceImpl.findById(PRODUCTS_DTO.getCategoryId(), SVETLANA.getPersonId()))
					.isInstanceOf(SecurityException.class);
		}
	}

	@Nested
	@Tag("FindAllIT")
	@DisplayName("Test category list retrieval functionality IT")
	class FindAllTest {

		@Test
		@DisplayName("Should return all categories for user IT")
		void findAllSuccessfulIT() {
			var result = categoryServiceImpl.findAll(ALEX_DTO);
			assertThat(result)
					.isNotEmpty()
					.hasSize(3)
					.extracting(CategoryDto::getCategoryName)
					.containsExactlyInAnyOrder("Зарплата", "Транспорт", "Продукты");
		}

		@Test
		@DisplayName("Should throw warn is empty  if user has no categories IT")
		void findAllEmptyIT() {
			var personId = UUID.randomUUID();
			var testPersonDto = PersonDto.builder().personId(personId).build();
			assertThatThrownBy(() -> categoryServiceImpl.findAll(testPersonDto))
					.isInstanceOf(IllegalArgumentException.class);
		}
	}

	@Nested
	@Tag("UpdateIT")
	@DisplayName("Test category update functionality IT")
	class UpdateTest {

		@Test
		@DisplayName("Should update category successfully IT")
		void updateSuccessfulIT() {
			var testCategoryDto = CategoryDto.builder()
					.categoryId(PRODUCTS_DTO.getCategoryId())
					.categoryName("Обновленное имя категории")
					.type(CategoryType.INCOME)
					.creatorDto(PRODUCTS_DTO.getCreatorDto())
					.build();

			var updated = categoryServiceImpl.update(testCategoryDto, testCategoryDto.getCreatorDto());

			assertThat(updated)
					.isPresent()
					.get()
					.extracting(CategoryDto::getCategoryName)
					.isEqualTo(testCategoryDto.getCategoryName());
		}

		@Test
		@DisplayName("Should throw warn if category to update is not found IT")
		void updateNotFoundIT() {
			var testCategoryDto = CategoryDto.builder()
					.categoryId(UUID.randomUUID())
					.categoryName("Несуществующая категория")
					.creatorDto(ALEX_DTO)
					.build();

			assertThatThrownBy(() -> categoryServiceImpl.update(testCategoryDto, ALEX_DTO))
					.isInstanceOf(IllegalArgumentException.class);
		}

		@Test
		@DisplayName("Should throw error if category belongs to another user IT")
		void updateWrongPersonIT() {
			var testCategoryDto = CategoryDto.builder()
					.categoryId(PRODUCTS_DTO.getCategoryId())
					.categoryName("Категория другого пользователя")
					.creatorDto(SVETLANA_DTO)
					.build();

			assertThatThrownBy(() -> categoryServiceImpl.update(testCategoryDto, SVETLANA_DTO))
					.isInstanceOf(SecurityException.class);
		}
	}

	@Nested
	@Tag("DeleteIT")
	@DisplayName("Test category delete functionality IT")
	class DeleteTest {

		@Test
		@DisplayName("Should delete category successfully IT")
		void deleteSuccessfulIT() {
			categoryServiceImpl.delete(PRODUCTS_DTO, ALEX_DTO);
			assertThat(categoryRepository.findById(PRODUCTS_DTO.getCategoryId())).isEmpty();
		}

		@Test
		@DisplayName("Should throw warn if category to delete is not found IT")
		void deleteNotFoundIT() {
			var testCategoryDto = CategoryDto.builder()
					.categoryId(UUID.randomUUID())
					.categoryName("Несуществующая категория")
					.creatorDto(ALEX_DTO)
					.build();

			assertThatThrownBy(() -> categoryServiceImpl.delete(testCategoryDto, ALEX_DTO))
					.isInstanceOf(IllegalArgumentException.class);
		}

		@Test
		@DisplayName("Should throw error if category belongs to another user IT")
		void deleteWrongPersonIT() {
			var testCategoryDto = CategoryDto.builder()
					.categoryId(PRODUCTS_DTO.getCategoryId())
					.categoryName("Категория другого пользователя")
					.creatorDto(SVETLANA_DTO)
					.build();

			assertThatThrownBy(() -> categoryServiceImpl.delete(testCategoryDto, SVETLANA_DTO))
					.isInstanceOf(SecurityException.class);
		}
	}
}
