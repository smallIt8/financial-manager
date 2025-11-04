package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exception.EntityNotFoundException;
import org.example.mapper.PersonMapper;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Person;
import org.example.repository.PersonRepository;
import org.example.security.context.SecurityPersonContext;
import org.example.service.PersonService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_PERSON_EMAIL_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_PERSON_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class PersonServiceImpl implements PersonService {

	private final PersonRepository personRepository;
	private final PersonMapper personMapper;
	private final PasswordEncoder passwordEncoder;
	private final SecurityPersonContext securityPersonContext;

	@Transactional
	@Override
	public PersonDto save(PersonDto personDto) {
		final var personEntity = personMapper.mapDtoToEntity(buildPerson(personDto));
		personRepository.save(personEntity);
		return personMapper.mapEntityToDto(personEntity);
	}

	private PersonDto buildPerson(PersonDto personDto) {
		return PersonDto.builder()
						.personId(UUID.randomUUID())
						.userName(personDto.getUserName().toLowerCase())
						.password(passwordEncoder.encode(personDto.getPassword()))
						.firstName(personDto.getFirstName())
						.lastName(personDto.getLastName())
						.email(personDto.getEmail().toLowerCase())
						.build();
	}

	@Transactional(readOnly = true)
	@Override
	public Person findById() {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		return personRepository.findById(currentPersonId)
							   .orElseThrow(() -> new EntityNotFoundException(
									   String.format(NOT_FOUND_PERSON_MESSAGE, currentPersonId)));
	}

	@Transactional(readOnly = true)
	@Override
	public Person findByEmail(String email) {
		return personRepository.findByEmail(email)
							   .orElseThrow(() -> new EntityNotFoundException(
									   String.format(NOT_FOUND_PERSON_EMAIL_MESSAGE, email)));

	}

	@Transactional
	@Override
	public Optional<PersonDto> update(PersonDto currentPersonDto) {
		var personUpdate = personMapper.mapDtoToEntity(buildPersonToUpdate(currentPersonDto));
		personRepository.save(personUpdate);
		return Optional.of(personMapper.mapEntityToDto(personUpdate));
	}

	@Transactional(readOnly = true)
	protected PersonDto buildPersonToUpdate(PersonDto currentPersonDto) {
		var personUpdate = personMapper.mapEntityToDto(findById());
		personUpdate.setFirstName(currentPersonDto.getFirstName());
		personUpdate.setLastName(currentPersonDto.getLastName());
		personUpdate.setEmail(currentPersonDto.getEmail().toLowerCase());
		return personUpdate;
	}

	@Transactional
	@Override
	public Optional<PersonDto> updatePassword(PersonDto currentPersonDto) {
		var personUpdatePassword = personMapper.mapDtoToEntity(updatePasswordPerson(currentPersonDto));
		personRepository.save(personUpdatePassword);
		return Optional.of(personMapper.mapEntityToDto(personUpdatePassword));
	}

	@Transactional(readOnly = true)
	protected PersonDto updatePasswordPerson(PersonDto currentPersonDto) {
		var personUpdatePassword = personMapper.mapEntityToDto(findById());
		personUpdatePassword.setPassword(passwordEncoder.encode(currentPersonDto.getPassword()));
		return personUpdatePassword;
	}

	@Transactional
	@Override
	public void delete() {
		var personToDelete = findById();
		log.info("Удаление текущего пользователя с ID: '{}'", personToDelete.getPersonId());
		personRepository.deleteById(personToDelete.getPersonId());
	}
}
