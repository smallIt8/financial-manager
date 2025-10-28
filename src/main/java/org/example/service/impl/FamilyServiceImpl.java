package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.mapper.FamilyMapper;
import org.example.mapper.PersonMapper;
import org.example.model.dto.FamilyDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Family;
import org.example.repository.FamilyRepository;
import org.example.service.FamilyService;
import org.example.service.PersonService;
import org.example.validator.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.util.ValidationDtoUtil.validateAnnotation;
import static org.example.util.constant.ErrorMessageConstant.ERROR_ACCESS_FAMILY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_FAMILY_BY_OWNER_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_FAMILY_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_MEMBER_FAMILY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_MEMBER_FAMILY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.MEMBER_OF_FAMILY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_FAMILY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_MEMBER_OF_FAMILY_MESSAGE;

@RequiredArgsConstructor
@Service
public class FamilyServiceImpl implements FamilyService {

	private final FamilyRepository familyRepository;
	private final FamilyMapper familyMapper;
	private final PersonService personService;
	private final PersonMapper personMapper;
	private final Validator<FamilyDto> validator;

	@Transactional
	@Override
	public FamilyDto save(FamilyDto familyDto) {
		final var familyEntity = familyMapper.mapDtoToEntity(buildFamily(familyDto));
		familyRepository.save(familyEntity);
		return familyMapper.mapEntityToDto(familyEntity);
	}

	private FamilyDto buildFamily(FamilyDto familyDto) {
		var violations = validateAnnotation(familyDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(familyDto);
		return FamilyDto.builder()
						.familyId(UUID.randomUUID())
						.familyName(familyDto.getFamilyName())
						.creatorDto(familyDto.getCreatorDto())
						.membersDto(new ArrayList<>(List.of(familyDto.getCreatorDto())))
						.build();
	}

	@Transactional
	@Override
	public void exitFamily(FamilyDto familyDto, PersonDto currentPersonDto) {
		var familyEntity = familyRepository.findById(familyDto.getFamilyId())
										   .orElseThrow(() -> new EntityNotFoundException(
												   String.format(NOT_FOUND_FAMILY_MESSAGE, familyDto.getFamilyId())));
		if (familyEntity.getCreator().getPersonId().equals(currentPersonDto.getPersonId())) {
			familyRepository.delete(familyEntity);
			return;
		}
		var removed = familyEntity.getMembers()
								  .removeIf(m -> m.getPersonId().equals(currentPersonDto.getPersonId()));
		if (removed) {
			familyRepository.save(familyEntity);
			return;
		}
		throw new SecurityException(NOT_MEMBER_OF_FAMILY_MESSAGE);
	}

	@Transactional
	@Override
	public void addMember(String email, FamilyDto familyDto, PersonDto currentPersonDto) {
		var personEntity = personService.findByEmail(email);
		var familyEntity = findById(familyDto.getFamilyId(), currentPersonDto.getPersonId());
		if (!familyEntity.getMembers().contains(personEntity)) {
			familyEntity.getMembers().add(personEntity);
			familyRepository.save(familyEntity);
		}
		throw new IllegalArgumentException(MEMBER_OF_FAMILY_MESSAGE);

	}

	@Transactional
	@Override
	public void removeMember(PersonDto membersDto, FamilyDto familyDto, PersonDto currentPersonDto) {
		var familyEntity = findById(familyDto.getFamilyId(), currentPersonDto.getPersonId());
		var removed = familyEntity.getMembers()
								  .removeIf(m -> m.getPersonId().equals(membersDto.getPersonId()));
		if (!removed) {
			throw new EntityNotFoundException(
					String.format(EMPTY_MEMBER_FAMILY_MESSAGE, membersDto.getPersonId(), familyEntity.getFamilyName())
			);
		}
		familyRepository.save(familyEntity);
	}

	@Transactional(readOnly = true)
	@Override
	public Family findById(UUID familyId, UUID currentPersonId) {
		var familyEntity = familyRepository.findById(familyId)
										   .orElseThrow(() -> new EntityNotFoundException(
												   String.format(NOT_FOUND_FAMILY_MESSAGE, familyId)));
		if (!familyEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new SecurityException(String.format(ERROR_ACCESS_FAMILY_MESSAGE, familyId, currentPersonId));
		}
		return familyEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public Family findByIdWithoutOwner(UUID familyId) {
		return familyRepository.findById(familyId)
							   .orElseThrow(() -> new EntityNotFoundException(
									   String.format(NOT_FOUND_FAMILY_MESSAGE, familyId)));
	}

	@Transactional(readOnly = true)
	@Override
	public List<FamilyDto> findAll(PersonDto currentPersonDto) {
		var families = familyRepository.findFamiliesByMembersPersonId(currentPersonDto.getPersonId());
		if (families.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_FAMILY_BY_PERSON_MESSAGE, currentPersonDto.getPersonId()));
		}
		return familyMapper.mapEntityToDtoList(families);
	}

	@Transactional(readOnly = true)
	@Override
	public List<FamilyDto> findAllFamiliesByCreator(PersonDto currentPersonDto) {
		var families = familyRepository.findFamiliesByCreatorPersonId(currentPersonDto.getPersonId());
		if (families.isEmpty()) {
			throw new IllegalArgumentException(
					String.format(EMPTY_LIST_FAMILY_BY_OWNER_PERSON_MESSAGE, currentPersonDto.getPersonId()));
		}
		return familyMapper.mapEntityToDtoList(families);
	}

	@Transactional(readOnly = true)
	@Override
	public List<PersonDto> findAllMembersExceptCurrent(FamilyDto familyDto, PersonDto currentPersonDto) {
		var familyEntity = findById(familyDto.getFamilyId(), currentPersonDto.getPersonId());
		var members = familyEntity.getMembers().stream()
								  .filter(member -> !member.getPersonId().equals(currentPersonDto.getPersonId()))
								  .map(personMapper::mapEntityToDto)
								  .toList();
		if (members.isEmpty()) {
			throw new IllegalArgumentException(
					String.format(EMPTY_LIST_MEMBER_FAMILY_MESSAGE, familyEntity.getFamilyId()));
		}
		return members;
	}

	@Transactional
	@Override
	public Optional<FamilyDto> update(FamilyDto familyDto, PersonDto currentPersonDto) {
		var familyUpdate = familyMapper.mapDtoToEntity(updateBuilderFamily(familyDto, currentPersonDto));
		familyRepository.save(familyUpdate);
		return Optional.of(familyMapper.mapEntityToDto(familyUpdate));
	}

	@Transactional(readOnly = true)
	protected FamilyDto updateBuilderFamily(FamilyDto familyDto, PersonDto currentPersonDto) {
		var familyUpdate = familyMapper.mapEntityToDto(
				findById(familyDto.getFamilyId(), currentPersonDto.getPersonId())
		);
		var violations = validateAnnotation(familyDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(familyDto);
		familyUpdate.setFamilyName(familyDto.getFamilyName());
		return familyUpdate;
	}

	@Transactional
	@Override
	public void delete(FamilyDto familyDto,
					   PersonDto currentPersonDto) { // тут еще и удаление участников должно быть
		var familyToDelete = findById(
				familyMapper.mapDtoToEntityLight(familyDto).getFamilyId(),
				personMapper.mapDtoToEntityLight(currentPersonDto).getPersonId()
		);
		familyRepository.delete(familyToDelete);
	}
}
