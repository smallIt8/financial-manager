package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.example.model.dto.PersonDto;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.support.SessionStatus;

@Slf4j
@Profile("dev-mvc")
@Controller
@RequestMapping("/api/V1/logout")
@Tag(name = "Logout Controller MVC", description = "Выход из системы")
public class LogoutControllerMvc extends BaseControllerMvc {

	@GetMapping
	@Operation(summary = "Выход из системы")
	public String logout(SessionStatus status, @ModelAttribute("currentPersonDto") PersonDto currentPersonDto) {
		status.setComplete();
		log.info("Пользователь с ID: '{}' вышел из системы", currentPersonDto.getPersonId());
		return "redirect:/api/V1/starts";
	}
}
