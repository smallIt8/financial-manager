package org.example.repository;

import org.example.model.entity.Transaction;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

	@EntityGraph(attributePaths = "category")
	Optional<Transaction> findByTransactionId(UUID transactionId);

	@EntityGraph(attributePaths = "category")
	List<Transaction> findAllByCreatorPersonId(UUID currentPersonId);

}
