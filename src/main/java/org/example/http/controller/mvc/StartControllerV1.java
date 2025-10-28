package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.model.dto.PersonDto;
import org.example.model.dto.PersonLoginDto;
import org.example.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/api/V1/starts")
@SessionAttributes("currentPersonDto")
@Tag(name = "Start Controller V1 MVC", description = "Стартовая страница приложения")
public class StartControllerV1 {

	private final PersonService personService;

	@GetMapping
	@Operation(summary = "Главная страница", description = "Отображение главной страницы приложения")
	public String mainPage() {
		return "index";
	}

	@GetMapping("/logins")
	@Operation(summary = "Аутентификация", description = "Отображение страницы аутентификации пользователя")
	public String loginPage() {
		log.info("Переход на страницу аутентификации");
		return "menu/start/login-person";
	}

	@PostMapping("/logins")
	@Operation(summary = "Аутентификация: отправка формы", description = "Страница аутентификации пользователя")
	public String login(@ModelAttribute PersonLoginDto personLoginDto, Model model, HttpSession session) {
		log.info("Попытка аутентификации пользователя '{}'", personLoginDto.userName());
		return personService.getPersonByUserName(personLoginDto)
							.map(currentPersonDto -> {
								model.addAttribute("currentPersonDto", currentPersonDto);
								session.setAttribute("currentPersonDto", currentPersonDto);
								return "redirect:/api/V1/main-person";
							})
							.orElse("redirect:logins");
	}

	@GetMapping("/registrations")
	@Operation(summary = "Регистрация", description = "Отображение страницы регистрации нового пользователя")
	public String registrationPage() {
		return "menu/start/registration-person";
	}

	@PostMapping("/registrations")
	@Operation(summary = "Регистрация: отправка формы", description = "Страница регистрации нового пользователя")
	public String registration(@ModelAttribute PersonDto personDto) {
		log.info("Попытка регистрации пользователя '{}'", personDto.getUserName());
		personService.save(personDto);
		return "redirect:logins";
	}
}
