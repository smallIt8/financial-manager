package org.example.security.context;

import org.example.model.dto.PersonDto;
import org.example.security.model.dto.PersonLoginDto;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SecurityPersonContext {

	public PersonDto getCurrentPerson() {
		var contextCurrentPerson = (PersonLoginDto) SecurityContextHolder
				.getContext()
				.getAuthentication()
				.getPrincipal();
		return contextCurrentPerson.personDto();
	}

	public UUID getCurrentPersonId() {
		return getCurrentPerson().getPersonId();
	}
}
