package org.example.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.annotation.QA;
import org.example.mapper.CategoryMapper;
import org.example.mapper.PersonMapper;
import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Category;
import org.example.model.entity.CategoryType;
import org.example.model.entity.Person;
import org.example.repository.CategoryRepository;
import org.example.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.ErrorMessageConstant.ERROR_ACCESS_CATEGORY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_CATEGORY_MESSAGE;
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
	private PersonMapper personMapper;

	@Spy
	@InjectMocks
	private CategoryServiceImpl categoryServiceImpl;

	private static final PersonDto ILIYA_DTO = PersonDto.builder().personId(UUID.randomUUID()).build();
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
														  .creator(ILIYA)
														  .build();

	@Nested
	@Tag("Save")
	@DisplayName("Test category save functionality")
	class SaveTest {

		@Test
		@DisplayName("Should save category successful")
		void saveShouldThrowSuccessful() {
			when(categoryMapper.mapDtoToEntity(any(CategoryDto.class))).thenReturn(PRODUCTS);

			categoryServiceImpl.save(PRODUCTS_DTO);
			verify(categoryRepository).save(PRODUCTS);
		}

		@Test
		@DisplayName("Should throw error when database save fails")
		void saveShouldThrowErrorDB() {
			when(categoryMapper.mapDtoToEntity(any(CategoryDto.class))).thenReturn(PRODUCTS);
			when(categoryRepository.save(PRODUCTS)).thenThrow(new RuntimeException("Date base error"));

			assertThatThrownBy(() -> categoryServiceImpl.save(PRODUCTS_DTO))
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");
			verify(categoryRepository).save(PRODUCTS);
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

			assertThatThrownBy(() -> categoryServiceImpl.save(emptyName))
					.isInstanceOf(RuntimeException.class);
			verify(categoryRepository, never()).save(any());
		}
	}

	@Nested
	@Tag("FindById")
	@DisplayName("Test category find by ID functionality")
	class FindByIdTest {

		@Test
		@DisplayName("Should find category by ID successfully")
		void findByIdShouldThrowSuccessful() {
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));

			var result = categoryServiceImpl.findById(PRODUCTS.getCategoryId(), ILIYA.getPersonId());

			assertThat(result.getCategoryName()).isEqualTo(PRODUCTS.getCategoryName());
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
		}

		@Test
		@DisplayName("Should throw warn category ID not found")
		void findByIdShouldThrowWarnNotFound() {
			when(categoryRepository.findById(any())).thenReturn(Optional.empty());

			assertThatThrownBy(() -> categoryServiceImpl.findById(PRODUCTS.getCategoryId(), ILIYA.getPersonId()))
					.isInstanceOf(EntityNotFoundException.class)
					.hasMessageContaining(NOT_FOUND_CATEGORY_MESSAGE);
			verify(categoryRepository).findById(PRODUCTS.getCategoryId());
		}

		@Test
		@DisplayName("Should throw error if category does not belong to current user")
		void findByIdShouldThrowDoesNotBelongCurrentPerson() {
			var ivan = Person.builder().personId(UUID.randomUUID()).build();
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));

			assertThatThrownBy(() -> categoryServiceImpl.findById(PRODUCTS.getCategoryId(), ivan.getPersonId()))
					.isInstanceOf(SecurityException.class)
					.hasMessageContaining(ERROR_ACCESS_CATEGORY_MESSAGE);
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
			when(categoryRepository.findAllByCreatorPersonId(ILIYA.getPersonId())).thenReturn(categories);
			when(categoryMapper.mapEntityToDtoList(categories)).thenReturn(List.of(PRODUCTS_DTO, ENTERTAINMENT_DTO));

			var result = categoryServiceImpl.findAll(ILIYA_DTO);

			assertThat(result).isNotEmpty()
							  .hasSize(2)
							  .extracting(CategoryDto::getCategoryName)
							  .containsExactlyInAnyOrder("Products", "Entertainment");
			verify(categoryRepository).findAllByCreatorPersonId(ILIYA.getPersonId());
		}

		@Test
		@DisplayName("Should throw warn is empty if user has no categories")
		void findAllShouldThrowWarnListIsEmpty() {
			when(categoryRepository.findAllByCreatorPersonId(any())).thenReturn(Collections.emptyList());

			assertThatThrownBy(() -> categoryServiceImpl.findAll(ILIYA_DTO))
					.isInstanceOf(IllegalArgumentException.class)
					.hasMessageContaining(EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE);
			verify(categoryRepository).findAllByCreatorPersonId(ILIYA.getPersonId());
		}

		@Test
		@DisplayName("Should throw error when database query fails")
		void findAllShouldThrowErrorDB() {
			when(categoryRepository.findAllByCreatorPersonId(any())).thenThrow(new RuntimeException("Date base error"));

			assertThatThrownBy(() -> categoryServiceImpl.findAll(ILIYA_DTO))
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");
			verify(categoryRepository).findAllByCreatorPersonId(ILIYA.getPersonId());
		}
	}

	@Nested
	@Tag("Update")
	@DisplayName("Test category update functionality")
	class UpdateTest {

		@Test
		@DisplayName("Should update category successfully")
		void updateSuccessful() {
			when(categoryMapper.mapDtoToEntity(PRODUCTS_DTO)).thenReturn(PRODUCTS);
			when(personMapper.mapDtoToEntity(ILIYA_DTO)).thenReturn(ILIYA);
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));
			when(categoryMapper.mapEntityToDto(any(Category.class))).thenReturn(PRODUCTS_DTO);

			var result = categoryServiceImpl.update(PRODUCTS_DTO, ILIYA_DTO);

			assertThat(result).isPresent();
			verify(categoryRepository).save(PRODUCTS);
		}

		@Test
		@DisplayName("Should throw warn if category to update is not found")
		void updateShouldThrowWarnNotFound() {
			when(categoryMapper.mapDtoToEntity(PRODUCTS_DTO)).thenReturn(PRODUCTS);
			when(personMapper.mapDtoToEntity(ILIYA_DTO)).thenReturn(ILIYA);
			doThrow(new EntityNotFoundException(NOT_FOUND_CATEGORY_MESSAGE))
					.when(categoryServiceImpl)
					.findById(PRODUCTS.getCategoryId(), ILIYA_DTO.getPersonId());

			assertThatThrownBy(() -> categoryServiceImpl.update(PRODUCTS_DTO, ILIYA_DTO))
					.isInstanceOf(IllegalArgumentException.class)
					.hasMessageContaining(NOT_FOUND_CATEGORY_MESSAGE);
			verify(categoryRepository, never()).save(any());
		}

		@Test
		@DisplayName("Should throw error when database update fails")
		void updateShouldThrowErrorDB() {
			when(categoryMapper.mapDtoToEntity(PRODUCTS_DTO)).thenReturn(PRODUCTS);
			when(personMapper.mapDtoToEntity(ILIYA_DTO)).thenReturn(ILIYA);
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));
			when(categoryRepository.save(PRODUCTS)).thenThrow(new RuntimeException("Date base error"));

			assertThatThrownBy(() -> categoryServiceImpl.update(PRODUCTS_DTO, ILIYA_DTO))
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");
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
			when(categoryMapper.mapDtoToEntityLight(PRODUCTS_DTO)).thenReturn(PRODUCTS);
			when(personMapper.mapDtoToEntity(ILIYA_DTO)).thenReturn(ILIYA);
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));

			categoryServiceImpl.delete(PRODUCTS_DTO, ILIYA_DTO);

			verify(categoryRepository).delete(PRODUCTS);
		}

		@Test
		@DisplayName("Should throw warn if category to delete is not found")
		void deleteShouldThrowWarnNotFound() {
			when(categoryMapper.mapDtoToEntityLight(PRODUCTS_DTO)).thenReturn(PRODUCTS);
			when(personMapper.mapDtoToEntity(ILIYA_DTO)).thenReturn(ILIYA);
			doThrow(new EntityNotFoundException(NOT_FOUND_CATEGORY_MESSAGE))
					.when(categoryServiceImpl)
					.findById(PRODUCTS.getCategoryId(), ILIYA_DTO.getPersonId());

			assertThatThrownBy(() -> categoryServiceImpl.delete(PRODUCTS_DTO, ILIYA_DTO))
					.isInstanceOf(IllegalArgumentException.class)
					.hasMessageContaining(NOT_FOUND_CATEGORY_MESSAGE);
			verify(categoryRepository, never()).delete(any());
		}

		@Test
		@DisplayName("Should throw error when database delete fails")
		void deleteShouldThrowErrorDB() {
			when(categoryMapper.mapDtoToEntityLight(PRODUCTS_DTO)).thenReturn(PRODUCTS);
			when(personMapper.mapDtoToEntity(ILIYA_DTO)).thenReturn(ILIYA);
			when(categoryRepository.findById(PRODUCTS.getCategoryId())).thenReturn(Optional.of(PRODUCTS));
			doThrow(new RuntimeException("Date base error")).when(categoryRepository).delete(PRODUCTS);

			assertThatThrownBy(() -> categoryServiceImpl.delete(PRODUCTS_DTO, ILIYA_DTO))
					.isInstanceOf(RuntimeException.class)
					.hasMessageContaining("Date base error");
			verify(categoryRepository).delete(PRODUCTS);
		}
	}
}
