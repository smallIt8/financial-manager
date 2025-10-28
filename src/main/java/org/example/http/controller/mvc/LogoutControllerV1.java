package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.example.model.dto.PersonDto;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Slf4j
@Controller
@RequestMapping("/api/V1/logout")
@SessionAttributes("currentPersonDto")
@Tag(name = "Logout Controller V1 MVC", description = "Выход из системы")
public class LogoutControllerV1 {

	@GetMapping
	@Operation(summary = "Выход из системы")
	public String logout(SessionStatus status, @SessionAttribute("currentPersonDto") PersonDto currentPersonDto) {
		status.setComplete();
		log.info("Пользователь с ID: '{}' вышел из системы", currentPersonDto.getPersonId());
		return "redirect:/api/V1/starts";
	}
}
