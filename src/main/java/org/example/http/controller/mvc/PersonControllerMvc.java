package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.http.controller.annotation.ErrorReturnPath;
import org.example.model.dto.PersonDto;
import org.example.service.PersonService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_DELETE_PERSON_MESSAGE;

@Profile("dev-mvc")
@RequiredArgsConstructor
@Controller
@RequestMapping("/api/V1/main-person")
@Tag(name = "Person Controller MVC", description = "Кабинет пользователя")
public class PersonControllerMvc extends BaseControllerMvc {

	private final PersonService personService;

	@GetMapping
	@Operation(summary = "Меню пользователя", description = "Отображение страницы меню пользователя")
	public String personMenu() {
		return "menu/person/person-menu";
	}

	@GetMapping("/update")
	@Operation(summary = "Меню обновление пользователя",
			   description = "Отображение страницы меню обновления пользователя")
	public String updatePersonPage() {
		return "menu/person/person-update";
	}

	@GetMapping("/update/{personId}")
	@Operation(summary = "Обновление данных текущего пользователя",
			   description = "Отображение страницы обновления данных текущего пользователя")
	public String updateDataPerson(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		model.addAttribute("person", currentPersonDto);
		return "menu/person/person-update";
	}

	@ErrorReturnPath("menu/person/person-update")
	@PostMapping("/update")
	@Operation(summary = "Обновление данных пользователя: отправка формы",
			   description = "Сохранение обновлённых данных пользователя")
	public String updateDataPerson(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
								   @ModelAttribute @Validated PersonDto personDto) {
		personDto.setPersonId(currentPersonDto.getPersonId());
		personService.update(personDto);
		return "redirect:update";
	}

	@GetMapping("/update-password")
	@Operation(summary = "Обновление пароля пользователя",
			   description = "Отображение страницы обновления пароля пользователя")
	public String updatePasswordPage() {
		return "menu/person/person-update-password";
	}

	@ErrorReturnPath("menu/person/person-update-password")
	@PostMapping("/update-password")
	@Operation(summary = "Обновление пароля пользователя: отправка формы",
			   description = "Сохранение обновленного пароля пользователя")
	public String updatePassword(@ModelAttribute @Validated PersonDto personDto) {
		personService.updatePassword(personDto);
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Удаление пользователя",
			   description = "Отображение страницы подтверждения удаления пользователя")
	public String deletePersonPage(Model model) {
		model.addAttribute("warningMessage", WARNING_DELETE_PERSON_MESSAGE);
		return "menu/person/person-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление пользователя: подтверждение",
			   description = "Удаление текущего пользователя из системы")
	public String deletePerson() {
		personService.delete();
		return "redirect:/logout";
	}
}
