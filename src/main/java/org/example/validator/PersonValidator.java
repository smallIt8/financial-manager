package org.example.validator;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.model.dto.PersonDto;
import org.example.repository.PersonRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.util.constant.ErrorMessageConstant.WARNING_EMAIL_CREATION_MESSAGE;
import static org.example.util.constant.ErrorMessageConstant.WARNING_USER_NAME_CREATION_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Component
public class PersonValidator implements Validator<PersonDto> {

	private final PersonRepository personRepository;

	@Transactional(readOnly = true)
	@Override
	public void validate(PersonDto personDto) {
		if (personDto.getPersonId() == null) {
			validateUniqueUserName(personDto);
			validateUniqueEmail(personDto);
		} else {
			validateUpdateEmail(personDto);
		}
	}

	private void validateUniqueUserName(PersonDto personDto) {
		if (personRepository.existsByUserNameIgnoreCase(personDto.getUserName())) {
			throw new IllegalArgumentException(String.format(
					WARNING_USER_NAME_CREATION_MESSAGE, personDto.getUserName()
			));
		}
	}

	private void validateUniqueEmail(PersonDto personDto) {
		if (personRepository.existsByEmailIgnoreCase(personDto.getEmail())) {
			throw new IllegalArgumentException(String.format(WARNING_EMAIL_CREATION_MESSAGE, personDto.getEmail()));
		}
	}

	private void validateUpdateEmail(PersonDto personDto) {
		if (personRepository.existsByEmailAndPersonIdNot(personDto.getEmail(), personDto.getPersonId())) {
			throw new IllegalArgumentException(String.format(WARNING_EMAIL_CREATION_MESSAGE, personDto.getEmail()));
		}
	}
}
