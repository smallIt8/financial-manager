package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.exception.EntityIllegalArgumentException;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.mapper.FamilyMapper;
import org.example.mapper.PersonMapper;
import org.example.model.dto.FamilyDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Family;
import org.example.repository.FamilyRepository;
import org.example.security.context.SecurityPersonContext;
import org.example.service.FamilyService;
import org.example.service.PersonService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_FAMILY_BY_OWNER_PERSON_MESSAGE;
import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_MEMBER_FAMILY_MESSAGE;
import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_MEMBER_FAMILY_MESSAGE;
import static org.example.exception.constant.message.ErrorMessageConstant.ERROR_ACCESS_FAMILY_MESSAGE;
import static org.example.exception.constant.message.InfoMessageConstant.MEMBER_OF_FAMILY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_FAMILY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_PERSON_BY_FAMILY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_MEMBER_OF_FAMILY_MESSAGE;

@RequiredArgsConstructor
@Service
public class FamilyServiceImpl implements FamilyService {

	private final FamilyRepository familyRepository;
	private final FamilyMapper familyMapper;
	private final PersonService personService;
	private final PersonMapper personMapper;
	private final SecurityPersonContext securityPersonContext;

	@Transactional
	@Override
	public FamilyDto save(FamilyDto familyDto) {
		final var familyEntity = familyMapper.mapDtoToEntity(buildFamily(familyDto));
		familyRepository.save(familyEntity);
		return familyMapper.mapEntityToDto(familyEntity);
	}

	private FamilyDto buildFamily(FamilyDto familyDto) {
		var currentPersonDto = securityPersonContext.getCurrentPerson();
		return FamilyDto.builder()
						.familyId(UUID.randomUUID())
						.familyName(familyDto.getFamilyName())
						.creatorDto(currentPersonDto)
						.membersDto(new ArrayList<>(List.of(familyDto.getCreatorDto())))
						.build();
	}

	@Transactional
	@Override
	public void exitFamily(FamilyDto familyDto) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var familyEntity = familyRepository.findById(familyDto.getFamilyId())
										   .orElseThrow(() -> new EntityNotFoundException(
												   String.format(NOT_FOUND_FAMILY_MESSAGE, familyDto.getFamilyId())));
		if (familyEntity.getCreator().getPersonId().equals(currentPersonId)) {
			familyRepository.delete(familyEntity);
			return;
		}
		var removed = familyEntity.getMembers()
								  .removeIf(m -> m.getPersonId().equals(currentPersonId));
		if (removed) {
			familyRepository.save(familyEntity);
		} else {
			throw new EntityIllegalArgumentException(NOT_MEMBER_OF_FAMILY_MESSAGE);
		}
	}

	@Transactional
	@Override
	public void addMember(String email, FamilyDto familyDto) {
		var personEntity = personService.findByEmail(email);
		var familyEntity = findById(familyDto.getFamilyId());
		if (!familyEntity.getMembers().contains(personEntity)) {
			familyEntity.getMembers().add(personEntity);
			familyRepository.save(familyEntity);
		} else {
			throw new EntityIllegalArgumentException(MEMBER_OF_FAMILY_MESSAGE);
		}
	}

	@Transactional
	@Override
	public void removeMember(PersonDto membersDto, FamilyDto familyDto) {
		var familyEntity = findById(familyDto.getFamilyId());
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
	public Family findById(UUID familyId) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var familyEntity = familyRepository.findById(familyId)
										   .orElseThrow(() -> new EntityNotFoundException(
												   String.format(NOT_FOUND_FAMILY_MESSAGE, familyId)));
		if (!familyEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new EntitySecurityException(
					String.format(ERROR_ACCESS_FAMILY_MESSAGE, familyId, currentPersonId));
		}
		return familyEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public Family findByIdWithoutCheckingOwner(UUID familyId) {
		return familyRepository.findById(familyId)
							   .orElseThrow(() -> new EntityNotFoundException(
									   String.format(NOT_FOUND_FAMILY_MESSAGE, familyId)));
	}

	@Transactional(readOnly = true)
	@Override
	public List<FamilyDto> findAll() {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var families = familyRepository.findFamiliesByCreatorPersonId(currentPersonId);
		if (families.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_FAMILY_BY_OWNER_PERSON_MESSAGE, currentPersonId));
		}
		return familyMapper.mapEntityToDtoList(families);
	}

	@Transactional(readOnly = true)
	@Override
	public List<FamilyDto> findAllFamiliesByJoinedMember() {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var families = familyRepository.findFamiliesByMembersPersonId(currentPersonId);
		if (families.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(NOT_FOUND_PERSON_BY_FAMILY_MESSAGE, currentPersonId));
		}
		return familyMapper.mapEntityToDtoList(families);
	}

	@Transactional(readOnly = true)
	@Override
	public List<PersonDto> findAllMembersExceptCurrent(FamilyDto familyDto) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var familyEntity = findById(familyDto.getFamilyId());
		var members = familyEntity.getMembers().stream()
								  .filter(member -> !member.getPersonId().equals(currentPersonId))
								  .map(personMapper::mapEntityToDto)
								  .toList();
		if (members.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_MEMBER_FAMILY_MESSAGE, familyEntity.getFamilyId()));
		}
		return members;
	}

	@Transactional
	@Override
	public Optional<FamilyDto> update(FamilyDto familyDto) {
		var familyUpdate = familyMapper.mapDtoToEntity(builderFamilyToUpdate(familyDto));
		familyRepository.save(familyUpdate);
		return Optional.of(familyMapper.mapEntityToDto(familyUpdate));
	}

	@Transactional(readOnly = true)
	protected FamilyDto builderFamilyToUpdate(FamilyDto familyDto) {
		var familyUpdate = familyMapper.mapEntityToDto(findById(familyDto.getFamilyId()));
		familyUpdate.setFamilyName(familyDto.getFamilyName());
		return familyUpdate;
	}

	@Transactional
	@Override
	public void delete(FamilyDto familyDto) { //TODO тут еще и удаление участников должно быть
		var familyToDelete = findById(familyDto.getFamilyId());
		familyRepository.deleteById(familyToDelete.getFamilyId());
	}
}
