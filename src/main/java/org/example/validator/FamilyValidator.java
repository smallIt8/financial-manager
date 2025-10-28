package org.example.validator;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.FamilyDto;
import org.example.repository.FamilyRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.util.constant.ErrorMessageConstant.WARNING_FAMILY_NAME_NOT_UNIQUE_MESSAGE;

@RequiredArgsConstructor
@Component
public class FamilyValidator implements Validator<FamilyDto> {

	private final FamilyRepository familyRepository;

	@Transactional(readOnly = true)
	@Override
	public void validate(FamilyDto familyDto) {
		if (familyDto.getFamilyId() == null) {
			validateUniqueFamilyName(familyDto);
		} else {
			validateUpdateFamilyName(familyDto);
		}
	}

	private void validateUniqueFamilyName(FamilyDto familyDto) {
		if (familyRepository.existsByFamilyNameIgnoreCaseAndCreatorPersonId(
				familyDto.getFamilyName(),
				familyDto.getCreatorDto().getPersonId()
		)) {
			throw new IllegalArgumentException(String.format(
					WARNING_FAMILY_NAME_NOT_UNIQUE_MESSAGE, familyDto.getFamilyName()
			));
		}
	}

	private void validateUpdateFamilyName(FamilyDto familyDto) {
		if (familyRepository.existsByFamilyNameIgnoreCaseAndCreatorPersonIdAndFamilyIdNot(
				familyDto.getFamilyName(),
				familyDto.getCreatorDto().getPersonId(),
				familyDto.getFamilyId()
		)) {
			throw new IllegalArgumentException(String.format(
					WARNING_FAMILY_NAME_NOT_UNIQUE_MESSAGE, familyDto.getFamilyName()
			));
		}
	}
}
