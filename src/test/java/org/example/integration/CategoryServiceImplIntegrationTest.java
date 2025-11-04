package org.example.integration;

import lombok.RequiredArgsConstructor;
import org.example.annotation.IT;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Category;
import org.example.model.entity.CategoryType;
import org.example.model.entity.Person;
import org.example.repository.CategoryRepository;
import org.example.security.context.SecurityPersonContext;
import org.example.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@IT
@Tag("Category")
@RequiredArgsConstructor
public class CategoryServiceImplIntegrationTest {

	private final CategoryRepository categoryRepository;
	private final CategoryServiceImpl categoryServiceImpl;
	private final SecurityPersonContext securityPersonContext;

	private static final PersonDto ALEX_DTO = PersonDto.builder()
													   .personId(UUID.fromString(
															   "11111111-1111-1111-1111-111111111111"))
													   .build();
	private static final CategoryDto PRODUCTS_DTO = CategoryDto.builder()
															   .categoryId(UUID.fromString(
																	   "bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"))
															   .categoryName("Продукты")
															   .type(CategoryType.EXPENSE)
															   .creatorDto(ALEX_DTO)
															   .build();
	private static final Person ALEX = Person.builder()
											 .personId(UUID.fromString("11111111-1111-1111-1111-111111111111"))
											 .build();
	private static final Person OLEG = Person.builder()
											 .personId(UUID.fromString("33333333-3333-3333-3333-333333333333"))
											 .build();
	private static final Person SVETLANA = Person.builder()
												 .personId(UUID.fromString("22222222-2222-2222-2222-222222222222"))
												 .build();
	private static final Category PRODUCTS = Category.builder()
													 .categoryId(
															 UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"))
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
											 .build();

			var savedCategory = categoryServiceImpl.save(testCategoryDto);

			assertThat(categoryRepository.findById(savedCategory.getCategoryId()))
					.isPresent()
					.get()
					.extracting(Category::getCategoryName)
					.isEqualTo(testCategoryDto.getCategoryName());
		}

		@Test
		@DisplayName("Should save category and set type correctly IT")
		void saveCategoryTypeIT() {
			var testCategoryDto = CategoryDto.builder()
											 .categoryName(PRODUCTS_DTO.getCategoryName())
											 .type(CategoryType.INCOME)
											 .build();

			var saved = categoryServiceImpl.save(testCategoryDto);

			assertThat(saved.getCategoryId()).isNotNull();
			assertThat(saved.getType()).isEqualTo(CategoryType.INCOME);
			assertThat(categoryRepository.findById(saved.getCategoryId()))
					.isPresent()
					.get()
					.extracting(Category::getCategoryName)
					.isEqualTo(PRODUCTS.getCategoryName());
		}

	}

	@Nested
	@Tag("FindByIdIT")
	@DisplayName("Test category find by ID functionality IT")
	class FindByIdTest {

		@Test
		@DisplayName("Should find category by ID successfully IT")
		void findByIdSuccessfulIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			assertThat(categoryServiceImpl.findById(PRODUCTS.getCategoryId()))
					.isNotNull()
					.extracting(Category::getCategoryName)
					.isEqualTo(PRODUCTS.getCategoryName());
		}

		@Test
		@DisplayName("Should throw warn if category ID not found IT")
		void findByIdNotFoundIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			assertThatThrownBy(() -> categoryServiceImpl.findById(UUID.randomUUID()))
					.isInstanceOf(EntityNotFoundException.class);
		}

		@Test
		@DisplayName("Should throw error if category does not belong to user IT")
		void findByIdWrongPersonIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(SVETLANA.getPersonId());

			assertThatThrownBy(() -> categoryServiceImpl.findById(PRODUCTS.getCategoryId()))
					.isInstanceOf(EntitySecurityException.class);
		}
	}

	@Nested
	@Tag("FindAllIT")
	@DisplayName("Test category list retrieval functionality IT")
	class FindAllTest {

		@Test
		@DisplayName("Should return all categories for user IT")
		void findAllSuccessfulIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			assertThat(categoryServiceImpl.findAll())
					.isNotEmpty()
					.hasSize(3)
					.extracting(CategoryDto::getCategoryName)
					.containsExactlyInAnyOrder("Зарплата", "Транспорт", "Продукты");
		}

		@Test
		@DisplayName("Should throw warn is empty  if user has no categories IT")
		void findAllEmptyIT() {
			var personId = UUID.randomUUID();
			when(securityPersonContext.getCurrentPersonId()).thenReturn(personId);

			assertThatThrownBy(categoryServiceImpl::findAll)
					.isInstanceOf(EntityNotFoundException.class);
		}
	}

	@Nested
	@Tag("FindAllByCreatorAndExpenseTypeIT")
	@DisplayName("Test findAllByCreatorAndExpenseType functionality IT")
	class FindAllByCreatorAndExpenseTypeTest {

		@Test
		@DisplayName("Should return all expense categories for current user IT")
		void findAllExpenseSuccessfulIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			assertThat(categoryServiceImpl.findAllByCreatorAndExpenseType())
					.isNotEmpty()
					.extracting(CategoryDto::getType)
					.allMatch(type -> type == CategoryType.EXPENSE);
		}

		@Test
		@DisplayName("Should throw exception if user has no expense categories IT")
		void findAllExpenseEmptyIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(UUID.randomUUID());

			assertThatThrownBy(categoryServiceImpl::findAllByCreatorAndExpenseType)
					.isInstanceOf(EntityNotFoundException.class);
		}

		@Test
		@DisplayName("Should return all categories of type EXPENSE for current user IT")
		void findAllExpenseTypeCorrectIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			assertThat(categoryServiceImpl.findAllByCreatorAndExpenseType())
					.isNotEmpty()
					.extracting(CategoryDto::getType)
					.allMatch(type -> type == CategoryType.EXPENSE);
		}

	}

	@Nested
	@Tag("FindAllByCreatorAndTypeIT")
	@DisplayName("Test findAllByCreatorAndType functionality IT")
	class FindAllByCreatorAndTypeTest {

		@Test
		@DisplayName("Should return all categories by type for current user IT")
		void findAllByTypeSuccessfulIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			assertThat(categoryServiceImpl.findAllByCreatorAndType(CategoryType.INCOME))
					.isNotEmpty()
					.extracting(CategoryDto::getType)
					.allMatch(type -> type == CategoryType.INCOME);
		}

		@Test
		@DisplayName("Should throw exception if user has no categories of necessary type IT")
		void findAllByTypeEmptyIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(OLEG.getPersonId());

			assertThatThrownBy(() -> categoryServiceImpl.findAllByCreatorAndType(CategoryType.EXPENSE))
					.isInstanceOf(EntityNotFoundException.class);
		}

		@Test
		@DisplayName("Should return user categories by type IT")
		void findAllByTypeCorrectTypeIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			assertThat(categoryServiceImpl.findAllByCreatorAndType(CategoryType.EXPENSE))
					.isNotEmpty()
					.extracting(CategoryDto::getType)
					.allMatch(type -> type == CategoryType.EXPENSE);
		}
	}

	@Nested
	@Tag("UpdateIT")
	@DisplayName("Test category update functionality IT")
	class UpdateTest {

		@Test
		@DisplayName("Should update category successfully IT")
		void updateSuccessfulIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			var testCategoryDto = CategoryDto.builder()
											 .categoryId(PRODUCTS_DTO.getCategoryId())
											 .categoryName("Обновленное имя категории")
											 .type(CategoryType.INCOME)
											 .build();

			assertThat(categoryServiceImpl.update(testCategoryDto))
					.isPresent()
					.get()
					.extracting(CategoryDto::getCategoryName)
					.isEqualTo(testCategoryDto.getCategoryName());
		}

		@Test
		@DisplayName("Should throw warn if category to update is not found IT")
		void updateNotFoundIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			var testCategoryDto = CategoryDto.builder()
											 .categoryId(UUID.randomUUID())
											 .categoryName("Несуществующая категория")
											 .build();

			assertThatThrownBy(() -> categoryServiceImpl.update(testCategoryDto))
					.isInstanceOf(EntityNotFoundException.class);
		}

		@Test
		@DisplayName("Should throw error if category belongs to another user IT")
		void updateWrongPersonIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(SVETLANA.getPersonId());

			var testCategoryDto = CategoryDto.builder()
											 .categoryId(PRODUCTS_DTO.getCategoryId())
											 .categoryName("Категория другого пользователя")
											 .build();

			assertThatThrownBy(() -> categoryServiceImpl.update(testCategoryDto))
					.isInstanceOf(EntitySecurityException.class);
		}
	}

	@Nested
	@Tag("DeleteIT")
	@DisplayName("Test category delete functionality IT")
	class DeleteTest {

		@Test
		@DisplayName("Should delete category successfully IT")
		void deleteSuccessfulIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			categoryServiceImpl.delete(PRODUCTS_DTO);

			assertThat(categoryRepository.findById(PRODUCTS_DTO.getCategoryId())).isEmpty();
		}

		@Test
		@DisplayName("Should throw warn if category to delete is not found IT")
		void deleteNotFoundIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ALEX.getPersonId());

			var testCategoryDto = CategoryDto.builder()
											 .categoryId(UUID.randomUUID())
											 .categoryName("Несуществующая категория")
											 .build();

			assertThatThrownBy(() -> categoryServiceImpl.delete(testCategoryDto))
					.isInstanceOf(EntityNotFoundException.class);
		}

		@Test
		@DisplayName("Should throw error if category belongs to another user IT")
		void deleteWrongPersonIT() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(SVETLANA.getPersonId());

			var testCategoryDto = CategoryDto.builder()
											 .categoryId(PRODUCTS_DTO.getCategoryId())
											 .categoryName("Категория другого пользователя")
											 .build();

			assertThatThrownBy(() -> categoryServiceImpl.delete(testCategoryDto))
					.isInstanceOf(EntitySecurityException.class);
		}
	}
}
