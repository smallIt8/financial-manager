package org.example.repository;

import org.example.model.entity.Category;
import org.example.model.entity.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

	List<Category> findAllByCreatorPersonId(UUID currentPersonId);

	List<Category> findAllByCreatorPersonIdAndType(UUID currentPersonId, CategoryType type);

	boolean existsByCategoryNameIgnoreCaseAndCreatorPersonId(String categoryName, UUID personId);

	boolean existsByCategoryNameIgnoreCaseAndCreatorPersonIdAndCategoryIdNot(String categoryName,
																			 UUID creatorId,
																			 UUID excludeCategoryId);
}
