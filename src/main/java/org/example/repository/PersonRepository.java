package org.example.repository;

import org.example.model.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PersonRepository extends JpaRepository<Person, UUID> {

	Optional<Person> findByUserName(String userName);

	boolean existsByUserName(String userName);

	boolean existsByEmail(String email);

	boolean existsByEmailAndPersonIdNot(String email, UUID currentPersonId);
}
