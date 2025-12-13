package org.example.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.example.model.dto.FamilyDto;
import org.example.repository.FamilyRepository;
import org.example.validator.annotation.FamilyInfoValid;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_FAMILY_NAME_NOT_UNIQUE_MESSAGE;

@RequiredArgsConstructor
@Component
public class FamilyInfoValidated implements ConstraintValidator<FamilyInfoValid, FamilyDto> {

	private final FamilyRepository familyRepository;

	@Transactional(readOnly = true)
	@Override
	public boolean isValid(FamilyDto familyDto, ConstraintValidatorContext context) {
		boolean valid = true;

		if (familyDto.getFamilyId() == null) {
			if (familyRepository.existsByFamilyNameIgnoreCaseAndCreatorPersonId(
					familyDto.getFamilyName(),
					familyDto.getCreatorDto().getPersonId())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_FAMILY_NAME_NOT_UNIQUE_MESSAGE, familyDto.getFamilyName()))
					   .addPropertyNode("familyName")
					   .addConstraintViolation();
				valid = false;
			}
		} else {
			if (familyRepository.existsByFamilyNameIgnoreCaseAndCreatorPersonIdAndFamilyIdNot(
					familyDto.getFamilyName(),
					familyDto.getCreatorDto().getPersonId(),
					familyDto.getFamilyId())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_FAMILY_NAME_NOT_UNIQUE_MESSAGE, familyDto.getFamilyName()))
					   .addPropertyNode("familyName")
					   .addConstraintViolation();
				valid = false;
			}
		}
		return valid;
	}
}
