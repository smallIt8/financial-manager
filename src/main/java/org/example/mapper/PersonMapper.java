package org.example.mapper;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.PersonDto;
import org.example.model.dto.PersonLoginDto;
import org.example.model.entity.Person;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Component
public class PersonMapper {

	public List<PersonDto> mapEntityToDtoList(List<Person> persons) {
		if (persons == null) return new ArrayList<>();
		return persons.stream()
					   .map(this::mapEntityToDtoLight)
					   .toList();
	}

	public PersonDto mapEntityToDto(Person person) {
		return PersonDto.builder()
				.personId(person.getPersonId())
				.userName(person.getUserName())
				.firstName(person.getFirstName())
				.lastName(person.getLastName())
				.email(person.getEmail())
				.build();
	}

	public PersonDto mapEntityToDtoLight(Person person) {
		return PersonDto.builder()
				.personId(person.getPersonId())
				.build();
	}

	public List<Person> mapDtoToEntityList(List<PersonDto> personsDto) {
		if (personsDto == null) return new ArrayList<>();
		return personsDto.stream()
						 .map(this::mapDtoToEntityLight)
						 .toList();
	}

	public Person mapDtoToEntity(PersonDto personDto) {
		return Person.builder()
				.personId(personDto.getPersonId())
				.userName(personDto.getUserName())
				.password(personDto.getPassword())
				.firstName(personDto.getFirstName())
				.lastName(personDto.getLastName())
				.email(personDto.getEmail())
				.build();
	}

	public Person mapDtoToEntityLight(PersonDto personDto) {
		return Person.builder()
				.personId(personDto.getPersonId())
				.build();
	}

	public Person mapLoginDtoToEntity(PersonLoginDto loginDto) {
		return Person.builder()
				.userName(loginDto.userName())
				.password(loginDto.password()) // сюда мы положим raw password для проверки
				.build();
	}

}
