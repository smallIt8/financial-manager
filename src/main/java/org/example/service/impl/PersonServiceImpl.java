package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.PersonMapper;
import org.example.model.dto.PersonDto;
import org.example.model.dto.PersonLoginDto;
import org.example.model.entity.Person;
import org.example.repository.PersonRepository;
import org.example.service.PersonService;
import org.example.validator.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

import static org.example.util.PasswordHashUtil.checkPassword;
import static org.example.util.PasswordHashUtil.hashPassword;
import static org.example.util.ValidationDtoUtil.validateAnnotation;
import static org.example.util.constant.ErrorMessageConstant.ERROR_ENTER_USER_NAME_OR_PASSWORD_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_PERSON_EMAIL_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_PERSON_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class PersonServiceImpl implements PersonService {

	private final PersonRepository personRepository;
	private final PersonMapper personMapper;
	private final Validator<PersonDto> validator;

	@Transactional(readOnly = true)
	@Override
	public Optional<PersonDto> getPersonByUserName(PersonLoginDto personLoginDto) {
		log.debug("Авторизация пользователя");
		final var personEntity = personMapper.mapLoginDtoToEntity(personLoginDto);
		var personOpt = personRepository.findByUserName(personEntity.getUserName().toLowerCase());

		if (personOpt.isPresent()) {
			var person = personOpt.get();
			if (checkPassword(personEntity.getPassword(), person.getPassword())) {
				log.info("Пользователь с ID: '{}' успешно аутентифицировался", person.getPersonId());
				return Optional.of(personMapper.mapEntityToDto(person));
			}
		}
		throw new IllegalArgumentException(ERROR_ENTER_USER_NAME_OR_PASSWORD_MESSAGE);
	}

	@Transactional
	@Override
	public PersonDto save(PersonDto personDto) {
		final var personEntity = personMapper.mapDtoToEntity(buildPerson(personDto));
		personRepository.save(personEntity);
		return personMapper.mapEntityToDto(personEntity);
	}

	private PersonDto buildPerson(PersonDto personDto) {
		var violations = validateAnnotation(personDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(personDto);
		var hashedPassword = hashPassword(personDto.getPassword());
		return PersonDto.builder()
						.personId(UUID.randomUUID())
						.userName(personDto.getUserName().toLowerCase())
						.password(hashedPassword)
						.firstName(personDto.getFirstName())
						.lastName(personDto.getLastName())
						.email(personDto.getEmail().toLowerCase())
						.build();

	}

	@Transactional(readOnly = true)
	@Override
	public Person findById(UUID currentPerson) {
		return personRepository.findById(currentPerson)
							   .orElseThrow(() -> new EntityNotFoundException(
									   String.format(NOT_FOUND_PERSON_MESSAGE, currentPerson)));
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
		var personUpdate = personMapper.mapDtoToEntity(updateBuildPerson(currentPersonDto));
		personRepository.save(personUpdate);
		return Optional.of(personMapper.mapEntityToDto(personUpdate));
	}

	@Transactional(readOnly = true)
	protected PersonDto updateBuildPerson(PersonDto currentPersonDto) {
		var personUpdate = personMapper.mapEntityToDto(findById(currentPersonDto.getPersonId()));
		var violations = validateAnnotation(currentPersonDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(currentPersonDto);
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
		var personUpdatePassword = personMapper.mapEntityToDto(findById(currentPersonDto.getPersonId()));
		var violations = validateAnnotation(currentPersonDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		var hashedPassword = hashPassword(currentPersonDto.getPassword());
		personUpdatePassword.setPassword(hashedPassword);
		return personUpdatePassword;
	}

	@Transactional
	@Override
	public void delete(PersonDto currentPersonDto) {
		var personToDelete = findById(personMapper.mapDtoToEntity(currentPersonDto).getPersonId());
		personRepository.delete(personToDelete);
	}
}
