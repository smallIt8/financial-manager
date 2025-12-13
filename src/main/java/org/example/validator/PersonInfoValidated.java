package org.example.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.example.model.dto.PersonDto;
import org.example.repository.PersonRepository;
import org.example.validator.annotation.PersonInfoValid;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_EMAIL_CREATION_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_USER_NAME_CREATION_MESSAGE;

@RequiredArgsConstructor
@Component
public class PersonInfoValidated implements ConstraintValidator<PersonInfoValid, PersonDto> {

	private final PersonRepository personRepository;

	@Transactional(readOnly = true)
	@Override
	public boolean isValid(PersonDto personDto, ConstraintValidatorContext context) {
		boolean valid = true;

		if (personDto.getPersonId() == null) {
			if (personRepository.existsByUserNameIgnoreCase(personDto.getUserName())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_USER_NAME_CREATION_MESSAGE, personDto.getUserName()))
					   .addPropertyNode("userName")
					   .addConstraintViolation();
				valid = false;
			}
			if (personRepository.existsByEmailIgnoreCase(personDto.getEmail())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_EMAIL_CREATION_MESSAGE, personDto.getEmail()))
					   .addPropertyNode("email")
					   .addConstraintViolation();
				valid = false;
			}
		} else {
			if (personRepository.existsByEmailAndPersonIdNot(personDto.getEmail(), personDto.getPersonId())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_EMAIL_CREATION_MESSAGE, personDto.getEmail()))
					   .addPropertyNode("email")
					   .addConstraintViolation();
				valid = false;
			}
		}
		return valid;
	}
}
