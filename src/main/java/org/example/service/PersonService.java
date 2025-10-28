package org.example.service;

import org.example.model.dto.PersonDto;
import org.example.model.dto.PersonLoginDto;
import org.example.model.entity.Person;

import java.util.Optional;
import java.util.UUID;

public interface PersonService {

	Optional<PersonDto> getPersonByUserName(PersonLoginDto personLoginDto);

	PersonDto save(PersonDto personDto);

	Optional<PersonDto> update(PersonDto currentPersonDto);

	Person findById(UUID currentPerson);

	Person findByEmail(String email);

	Optional<PersonDto> updatePassword(PersonDto currentPersonDto);

	void delete(PersonDto currentPersonDto);
}
