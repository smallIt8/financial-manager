package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
import static org.example.exception.constant.message.InfoMessageConstant.INFO_MEMBER_OF_FAMILY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_FAMILY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_PERSON_BY_FAMILY_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_MEMBER_OF_FAMILY_MESSAGE;

@Slf4j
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
		var familyEntity = findByIdWithoutCheckingOwner(familyDto.getFamilyId());
		if (familyEntity.getCreator().getPersonId().equals(currentPersonId)) {
			familyRepository.delete(familyEntity);
			log.debug("Выход пользователя с ID: '{}' из своей семейной группы c ID: '{}', путем удаления группы",
					  currentPersonId,
					  familyEntity.getFamilyId());
			return;
		}
		var exit = familyEntity.getMembers().removeIf(m -> m.getPersonId().equals(currentPersonId));
		log.debug("Выход пользователя с ID: '{}' из семейной группы c ID: '{}', путем удаления записи в связанной таблицы",
				  currentPersonId,
				  familyEntity.getFamilyId());
		if (exit) {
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
		if (familyEntity.getMembers().stream().noneMatch(m -> m.getPersonId().equals(personEntity.getPersonId()))) {
			familyEntity.getMembers().add(personEntity);
			familyRepository.save(familyEntity);
		} else {
			throw new EntityIllegalArgumentException(INFO_MEMBER_OF_FAMILY_MESSAGE);
		}
	}

	@Transactional
	@Override
	public void removeMember(UUID membersId, UUID familyId) {
		var familyEntity = findById(familyId);
		var removed = familyEntity.getMembers().removeIf(m -> m.getPersonId().equals(membersId));
		log.debug("Исключение пользователя с ID: '{}' из семейной группы c ID: '{}' пользователя c ID: '{}'",
				  membersId,
				  familyEntity.getFamilyId(),
				  familyEntity.getCreator().getPersonId());
		if (removed) {
			familyRepository.save(familyEntity);
		} else {
			throw new EntityNotFoundException(
					String.format(EMPTY_MEMBER_FAMILY_MESSAGE, membersId, familyEntity.getFamilyName()));
		}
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
	public Family findByIdWithoutCheckingOwner(UUID familyId) {
		return familyRepository.findById(familyId)
							   .orElseThrow(() -> new EntityNotFoundException(
									   String.format(NOT_FOUND_FAMILY_MESSAGE, familyId)));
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
		log.debug("Возвращаем '{}' семейных групп в которых состоим", families.size());
		return familyMapper.mapEntityToDtoList(families);
	}

	@Transactional(readOnly = true)
	@Override
	public List<PersonDto> findAllMembersExceptCurrent(UUID familyId) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var familyEntity = findById(familyId);
		var members = familyEntity.getMembers().stream()
								  .filter(member -> !member.getPersonId().equals(currentPersonId))
								  .map(personMapper::mapEntityToDto)
								  .toList();
		if (members.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_MEMBER_FAMILY_MESSAGE, familyEntity.getFamilyId()));
		}
		log.debug("Возвращаем '{}' участников семейной группы с ID: '{}', исключая пользователя c ID: '{}'",
				  members.size(),
				  familyEntity.getFamilyId(),
				  currentPersonId);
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
	public void delete(FamilyDto familyDto) {
		var familyToDelete = findById(familyDto.getFamilyId());
		familyRepository.deleteById(familyToDelete.getFamilyId());
	}
}
