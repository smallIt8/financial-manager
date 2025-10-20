package org.example.http.mvc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Tag(name = "StartController", description = "Стартовые страницы приложения")
public class StartController {

	@GetMapping({"", "/"})
	@Operation(summary = "Главная страница", description = "Отображение главной страницы приложения")
	public String index() {
		return "index";
	}

	@GetMapping("/auth")
	@Operation(summary = "Авторизация", description = "Страница авторизации пользователя")
	public String auth() {
		return "menu/start/auth-person";
	}

	@GetMapping("/register")
	@Operation(summary = "Регистрация", description = "Страница регистрации нового пользователя")
	public String register() {
		return "menu/start/registration-person";
	}
}
