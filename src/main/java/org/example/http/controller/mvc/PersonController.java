package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/V1/main-person")
@Tag(name = "Person Controller V1 MVC", description = "Кабинет пользователя")
public class PersonController {


	@GetMapping
	public String mainPersonPage() {
		return "menu/person/person-menu";
	}

	@GetMapping("/update")
	public String updatePersonPage() {
		return "menu/person/person-update";
	}

	@GetMapping("/delete")
	public String deletePersonPage() {
		return "menu/person/person-delete";
	}

}
