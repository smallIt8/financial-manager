package org.example.repository;

import org.example.model.entity.FinancialGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FinancialGoalRepository extends JpaRepository<FinancialGoal, UUID> {

	List<FinancialGoal> findAllByCreatorPersonId(UUID currentPersonId);

	boolean existsByFinancialGoalNameIgnoreCaseAndCreatorPersonId(String financialGoalName, UUID personId);

	boolean existsByFinancialGoalNameIgnoreCaseAndCreatorPersonIdAndFinancialGoalIdNot(String FinancialGoalName,
																					   UUID creatorId,
																					   UUID excludeFinancialGoalId
	);
}
