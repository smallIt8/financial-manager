package org.example.repository;

import org.example.model.entity.Budget;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, UUID> {

	@EntityGraph(attributePaths = "category")
	Optional<Budget> findByBudgetId(UUID budgetId);

	@EntityGraph(attributePaths = "category")
	List<Budget> findAllByCreatorPersonId(UUID currentPersonId);
}
