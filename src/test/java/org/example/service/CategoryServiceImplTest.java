package org.example.service;

import org.example.annotation.QA;
import org.example.exception.EntityIllegalArgumentException;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.mapper.CategoryMapper;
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
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_EXPENSE_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_TYPE_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.ErrorMessageConstant.ERROR_ACCESS_CATEGORY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_CATEGORY_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_CATEGORY_NAME_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_DELETE_CATEGORY_USED_MESSAGE;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@QA
@Tag("Category")
class CategoryServiceImplTest {

	@Mock
	private CategoryRepository categoryRepository;

	@Mock
	private CategoryMapper categoryMapper;

	@Mock
	private SecurityPersonContext securityPersonContext;

	@InjectMocks
	private CategoryServiceImpl categoryServiceImpl;

	private static final PersonDto ILIYA_DTO = PersonDto.builder()
														.personId(UUID.randomUUID())
														.build();
	private static final CategoryDto PRODUCTS_DTO = CategoryDto.builder()
															   .categoryId(UUID.randomUUID())
															   .categoryName("Products")
															   .creatorDto(ILIYA_DTO)
															   .build();
	private static final CategoryDto ENTERTAINMENT_DTO = CategoryDto.builder()
																	.categoryId(UUID.randomUUID())
																	.categoryName("Entertainment")
																	.creatorDto(ILIYA_DTO)
																	.build();
	private static final Person ILIYA = Person.builder().personId(ILIYA_DTO.getPersonId()).build();
	private static final Category PRODUCTS = Category.builder()
													 .categoryId(PRODUCTS_DTO.getCategoryId())
													 .categoryName(PRODUCTS_DTO.getCategoryName())
													 .creator(ILIYA)
													 .build();
	private static final Category ENTERTAINMENT = Category.builder()
														  .categoryId(ENTERTAINMENT_DTO.getCategoryId())
														  .categoryName(ENTERTAINMENT_DTO.getCategoryName())
														  .creator(ILIYA).build();

	@Nested
	@Tag("Save")
	@DisplayName("Test category save functionality")
	class SaveTest {

		@Test
		@DisplayName("Should save category successful")
		void saveShouldThrowSuccessful() {
			when(securityPersonContext.getCurrentPerson()).thenReturn(ILIYA_DTO);
			when(categoryMapper.mapDtoToEntity(any(CategoryDto.class))).thenReturn(PRODUCTS);
			when(categoryRepository.save(PRODUCTS)).thenReturn(PRODUCTS);
			when(categoryMapper.mapEntityToDto(PRODUCTS)).thenReturn(PRODUCTS_DTO);

			assertThat(categoryServiceImpl.save(PRODUCTS_DTO))
					.isNotNull()
					.extracting(CategoryDto::getCategoryName)
					.isEqualTo("Products");

			verify(securityPersonContext).getCurrentPerson();
			verify(categoryMapper).mapDtoToEntity(any(CategoryDto.class));
			verify(categoryRepository).save(PRODUCTS);
			verify(categoryMapper).mapEntityToDto(PRODUCTS);
		}

		@Test
		@DisplayName("Should throw error when database save fails")
		void saveShouldThrowErrorDB() {
			when(securityPersonContext.getCurrentPerson()).thenReturn(ILIYA_DTO);
			when(categoryMapper.mapDtoToEntity(any(CategoryDto.class))).thenReturn(PRODUCTS);
			when(categoryRepository.save(PRODUCTS)).thenThrow(new RuntimeException("Date base error"));

			assertThatThrownBy(() -> categoryServiceImpl.save(PRODUCTS_DTO))
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");

			verify(securityPersonContext).getCurrentPerson();
			verify(categoryMapper).mapDtoToEntity(any(CategoryDto.class));
			verify(categoryRepository).save(PRODUCTS);
			verify(categoryMapper, never()).mapEntityToDto(any());
		}

		@Test
		@DisplayName("Should throw warn for invalid category name")
		void saveShouldThrowWarnEmptyName() {
			var emptyName = CategoryDto.builder()
									   .categoryId(UUID.randomUUID())
									   .categoryName(null)
									   .type(CategoryType.INCOME)
									   .creatorDto(ILIYA_DTO)
									   .build();

			when(securityPersonContext.getCurrentPerson()).thenReturn(ILIYA_DTO);
			when(categoryMapper.mapDtoToEntity(any(CategoryDto.class))).thenThrow(
					new RuntimeException(WARNING_CATEGORY_NAME_NOT_NULL_MESSAGE));

			assertThatThrownBy(() -> categoryServiceImpl.save(emptyName)).isInstanceOf(RuntimeException.class)
																		 .hasMessageContaining(
																				 WARNING_CATEGORY_NAME_NOT_NULL_MESSAGE);

			verify(securityPersonContext).getCurrentPerson();
			verify(categoryMapper).mapDtoToEntity(any(CategoryDto.class));
			verify(categoryRepository, never()).save(any());
			verify(categoryMapper, never()).mapEntityToDto(any());
		}
	}

	@Nested
	@Tag("FindById")
	@DisplayName("Test category find by ID functionality")
	class FindByIdTest {

		@Test
		@DisplayName("Should find category by ID successfully")
		void findByIdShouldThrowSuccessful() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));

			assertThat(categoryServiceImpl.findById(PRODUCTS.getCategoryId()))
					.isNotNull()
					.extracting(Category::getCategoryName)
					.isEqualTo("Products");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
		}

		@Test
		@DisplayName("Should throw warn category ID not found")
		void findByIdShouldThrowWarnNotFound() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.empty());

			assertThatThrownBy(() -> categoryServiceImpl.findById(PRODUCTS.getCategoryId())).isInstanceOf(
					EntityNotFoundException.class).hasMessageContaining(
					String.format(NOT_FOUND_CATEGORY_MESSAGE, PRODUCTS.getCategoryId()));

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
		}

		@Test
		@DisplayName("Should throw error if category does not belong to current user")
		void findByIdShouldThrowDoesNotBelongCurrentPerson() {
			var ivanId = UUID.randomUUID();
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ivanId);
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));

			assertThatThrownBy(() -> categoryServiceImpl.findById(PRODUCTS.getCategoryId())).isInstanceOf(
					EntitySecurityException.class).hasMessageContaining(
					String.format(ERROR_ACCESS_CATEGORY_MESSAGE, PRODUCTS.getCategoryId(), ivanId));

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
		}
	}

	@Nested
	@Tag("FindAll")
	@DisplayName("Test category list retrieval functionality")
	class FindAllTest {

		@Test
		@DisplayName("Should return all categories for user")
		void findAllSuccessful() {
			var categories = List.of(PRODUCTS, ENTERTAINMENT);

			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonId(ILIYA.getPersonId())).thenReturn(categories);
			when(categoryMapper.mapEntityToDtoList(categories)).thenReturn(List.of(PRODUCTS_DTO, ENTERTAINMENT_DTO));

			assertThat(categoryServiceImpl.findAll())
					.isNotEmpty()
					.hasSize(2)
					.extracting(CategoryDto::getCategoryName)
					.containsExactlyInAnyOrder("Products", "Entertainment");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonId(ILIYA.getPersonId());
			verify(categoryMapper).mapEntityToDtoList(categories);
		}

		@Test
		@DisplayName("Should throw warn is empty if user has no categories")
		void findAllShouldThrowWarnListIsEmpty() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonId(ILIYA.getPersonId())).thenReturn(Collections.emptyList());

			assertThatThrownBy(() -> categoryServiceImpl.findAll())
					.isInstanceOf(EntityNotFoundException.class)
					.hasMessageContaining(String.format(EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE, ILIYA.getPersonId()));

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonId(ILIYA.getPersonId());
			verify(categoryMapper, never()).mapEntityToDtoList(any());
		}

		@Test
		@DisplayName("Should throw error when database query fails")
		void findAllShouldThrowErrorDB() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonId(ILIYA.getPersonId()))
					.thenThrow(new RuntimeException("Date base error"));

			assertThatThrownBy(() -> categoryServiceImpl.findAll())
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonId(ILIYA.getPersonId());
			verify(categoryMapper, never()).mapEntityToDtoList(any());
		}
	}

	@Nested
	@Tag("FindAllByCreatorAndExpenseType")
	@DisplayName("Test category list retrieval by type expense functionality")
	class FindAllByCreatorAndExpenseTypeTest {

		@Test
		@DisplayName("Should return all expense categories for user")
		void findAllByCreatorAndExpenseTypeSuccessful() {
			var categories = List.of(PRODUCTS, ENTERTAINMENT);

			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), CategoryType.EXPENSE))
					.thenReturn(categories);
			when(categoryMapper.mapEntityToDtoList(categories)).thenReturn(List.of(PRODUCTS_DTO, ENTERTAINMENT_DTO));

			assertThat(categoryServiceImpl.findAllByCreatorAndExpenseType())
					.isNotEmpty()
					.hasSize(2)
					.extracting(CategoryDto::getCategoryName)
					.containsExactlyInAnyOrder("Products", "Entertainment");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), CategoryType.EXPENSE);
			verify(categoryMapper).mapEntityToDtoList(categories);
		}

		@Test
		@DisplayName("Should throw warn is empty if user has no expense categories")
		void findAllByCreatorAndExpenseTypeShouldThrowWarnListIsEmpty() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), CategoryType.EXPENSE))
					.thenReturn(Collections.emptyList());

			assertThatThrownBy(() -> categoryServiceImpl.findAllByCreatorAndExpenseType())
					.isInstanceOf(EntityNotFoundException.class)
					.hasMessageContaining(
							String.format(EMPTY_LIST_EXPENSE_CATEGORY_BY_PERSON_MESSAGE, ILIYA.getPersonId()));

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), CategoryType.EXPENSE);
			verify(categoryMapper, never()).mapEntityToDtoList(any());
		}

		@Test
		@DisplayName("Should throw error when database query fails")
		void findAllByCreatorAndExpenseTypeShouldThrowErrorDB() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), CategoryType.EXPENSE))
					.thenThrow(new RuntimeException("Date base error"));

			assertThatThrownBy(() -> categoryServiceImpl.findAllByCreatorAndExpenseType())
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), CategoryType.EXPENSE);
			verify(categoryMapper, never()).mapEntityToDtoList(any());
		}
	}

	@Nested
	@Tag("FindAllByCreatorAndType")
	@DisplayName("Test category list retrieval by type functionality")
	class FindAllByCreatorAndTypeTest {

		@Test
		@DisplayName("Should return all categories for user by type")
		void findAllByCreatorAndTypeSuccessful() {
			var categories = List.of(PRODUCTS, ENTERTAINMENT);
			var type = CategoryType.INCOME;

			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), type))
					.thenReturn(categories);
			when(categoryMapper.mapEntityToDtoList(categories)).thenReturn(List.of(PRODUCTS_DTO, ENTERTAINMENT_DTO));

			assertThat(categoryServiceImpl.findAllByCreatorAndType(type))
					.isNotEmpty()
					.hasSize(2)
					.extracting(CategoryDto::getCategoryName)
					.containsExactlyInAnyOrder("Products", "Entertainment");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), type);
			verify(categoryMapper).mapEntityToDtoList(categories);
		}

		@Test
		@DisplayName("Should throw warn is empty if user has no categories by type")
		void findAllByCreatorAndTypeShouldThrowWarnListIsEmpty() {
			var type = CategoryType.INCOME;

			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), type))
					.thenReturn(Collections.emptyList());

			assertThatThrownBy(() -> categoryServiceImpl.findAllByCreatorAndType(type))
					.isInstanceOf(EntityNotFoundException.class)
					.hasMessageContaining(
							String.format(EMPTY_LIST_TYPE_CATEGORY_BY_PERSON_MESSAGE, type, ILIYA.getPersonId()));

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), type);
			verify(categoryMapper, never()).mapEntityToDtoList(any());
		}

		@Test
		@DisplayName("Should throw error when database query fails")
		void findAllByCreatorAndTypeShouldThrowErrorDB() {
			var type = CategoryType.INCOME;

			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), type))
					.thenThrow(new RuntimeException("Date base error"));

			assertThatThrownBy(() -> categoryServiceImpl.findAllByCreatorAndType(type))
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findAllByCreatorPersonIdAndType(ILIYA.getPersonId(), type);
			verify(categoryMapper, never()).mapEntityToDtoList(any());
		}
	}

	@Nested
	@Tag("Update")
	@DisplayName("Test category update functionality")
	class UpdateTest {

		@Test
		@DisplayName("Should update category successfully")
		void updateSuccessful() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryMapper.mapDtoToEntity(PRODUCTS_DTO)).thenReturn(PRODUCTS);
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));
			when(categoryMapper.mapEntityToDto(PRODUCTS)).thenReturn(PRODUCTS_DTO);
			when(categoryRepository.save(PRODUCTS)).thenReturn(PRODUCTS);

			assertThat(categoryServiceImpl.update(PRODUCTS_DTO))
					.isPresent()
					.get()
					.extracting(CategoryDto::getCategoryName)
					.isEqualTo("Products");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
			verify(categoryMapper).mapDtoToEntity(PRODUCTS_DTO);
			verify(categoryRepository).save(PRODUCTS);
		}

		@Test
		@DisplayName("Should throw warn if category to update is not found")
		void updateShouldThrowWarnNotFound() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.empty());

			assertThatThrownBy(() -> categoryServiceImpl.update(PRODUCTS_DTO))
					.isInstanceOf(EntityNotFoundException.class)
					.hasMessageContaining(String.format(NOT_FOUND_CATEGORY_MESSAGE, PRODUCTS.getCategoryId()));

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
			verify(categoryMapper, never()).mapDtoToEntity(any());
			verify(categoryRepository, never()).save(any());
			verify(categoryMapper, never()).mapEntityToDto(any());
		}

		@Test
		@DisplayName("Should throw error when database update fails")
		void updateShouldThrowErrorDB() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));
			when(categoryMapper.mapDtoToEntity(PRODUCTS_DTO)).thenReturn(PRODUCTS);
			when(categoryMapper.mapEntityToDto(PRODUCTS)).thenReturn(PRODUCTS_DTO);
			when(categoryRepository.save(PRODUCTS)).thenThrow(new RuntimeException("Date base error"));

			assertThatThrownBy(() -> categoryServiceImpl.update(PRODUCTS_DTO))
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
			verify(categoryMapper).mapDtoToEntity(PRODUCTS_DTO);
			verify(categoryMapper).mapEntityToDto(PRODUCTS);
			verify(categoryRepository).save(PRODUCTS);
		}
	}

	@Nested
	@Tag("Delete")
	@DisplayName("Test category delete functionality")
	class DeleteTest {

		@Test
		@DisplayName("Should delete category successfully")
		void deleteSuccessful() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));

			categoryServiceImpl.delete(PRODUCTS_DTO);

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
			verify(categoryRepository).deleteById(PRODUCTS.getCategoryId());
		}

		@Test
		@DisplayName("Should throw warn if category to delete is not found")
		void deleteShouldThrowWarnNotFound() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.empty());

			assertThatThrownBy(() -> categoryServiceImpl.delete(PRODUCTS_DTO))
					.isInstanceOf(EntityNotFoundException.class)
					.hasMessageContaining(String.format(NOT_FOUND_CATEGORY_MESSAGE, PRODUCTS.getCategoryId()));

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
			verify(categoryRepository, never()).deleteById(any());
		}

		@Test
		@DisplayName("Should throw error when database delete fails")
		void deleteShouldThrowErrorDB() {
			when(securityPersonContext.getCurrentPersonId()).thenReturn(ILIYA.getPersonId());
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));
			doThrow(new RuntimeException("Date base error")).when(categoryRepository).deleteById(PRODUCTS.getCategoryId());

			assertThatThrownBy(() -> categoryServiceImpl.delete(PRODUCTS_DTO))
					.isInstanceOf(EntityIllegalArgumentException.class)
					.hasMessageContaining(String.format(WARNING_DELETE_CATEGORY_USED_MESSAGE, PRODUCTS.getCategoryId()));

			verify(securityPersonContext).getCurrentPersonId();
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
			verify(categoryRepository).deleteById(PRODUCTS.getCategoryId());
		}
	}
}
