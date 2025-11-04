package org.example.http.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StartController {

	@GetMapping({"", "/"})
	public String index() {
		return "index";
	}

	@GetMapping("/auth")
	public String auth() {
		return "menu/start/auth-person";
	}

	@GetMapping("/register")
	public String register() {
		return "menu/start/registration-person";
	}
}
