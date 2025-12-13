package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.http.controller.annotation.ErrorReturnPath;
import org.example.model.dto.PersonDto;
import org.example.service.PersonService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Profile("dev-mvc")
@RequiredArgsConstructor
@Controller
@RequestMapping("/api/V1/starts")
@Tag(name = "Start Controller MVC", description = "Стартовая страница приложения")
public class StartControllerMvc {

	private final PersonService personService;

	@GetMapping
	@Operation(summary = "Главная страница", description = "Отображение главной страницы приложения")
	public String mainPage() {
		return "index";
	}

	@GetMapping("/logins")
	@Operation(summary = "Аутентификация", description = "Отображение страницы аутентификации пользователя")
	public String loginPage() {
		return "menu/start/login-person";
	}

	@GetMapping("/registrations")
	@Operation(summary = "Регистрация", description = "Отображение страницы регистрации нового пользователя")
	public String registrationPage() {
		return "menu/start/registration-person";
	}

	@ErrorReturnPath("menu/start/registration-person")
	@PostMapping("/registrations")
	@Operation(summary = "Регистрация: отправка формы", description = "Страница регистрации нового пользователя")
	public String registration(@ModelAttribute @Validated PersonDto personDto) {
		personService.save(personDto);
		return "redirect:logins";
	}
}
