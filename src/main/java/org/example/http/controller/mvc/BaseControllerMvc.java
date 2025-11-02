package org.example.http.controller.mvc;

import org.example.model.dto.PersonDto;
import org.example.security.model.dto.PersonLoginDto;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ModelAttribute;

@Profile("dev-mvc")
public abstract class BaseControllerMvc {

	@ModelAttribute("currentPersonDto")
	public PersonDto addCurrentPersonDtoAttribute() {
		var contextCurrentPersonDto = (PersonLoginDto) SecurityContextHolder
				.getContext()
				.getAuthentication()
				.getPrincipal();
		return contextCurrentPersonDto.personDto();
	}
}
