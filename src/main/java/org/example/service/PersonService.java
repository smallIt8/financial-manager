package org.example.service;

import org.example.model.dto.PersonDto;
import org.example.model.entity.Person;

import java.util.Optional;
import java.util.UUID;

public interface PersonService {

	Optional<PersonDto> getPersonByUserName(PersonDto personDto);

	void save(PersonDto personDto);

	Optional<PersonDto> update(PersonDto currentPersonDto);

	Optional<Person> findById(UUID currentPerson);

	Optional<PersonDto> updatePassword(PersonDto currentPersonDto);

	void delete(PersonDto currentPersonDto);
}
