package org.example.service;

import org.example.model.dto.PersonDto;
import org.example.model.entity.Person;

import java.util.Optional;

public interface PersonService {

	PersonDto save(PersonDto personDto);

	Optional<PersonDto> update(PersonDto currentPersonDto);

	Person findById();

	Person findByEmail(String email);

	Optional<PersonDto> updatePassword(PersonDto currentPersonDto);

	void delete();
}
