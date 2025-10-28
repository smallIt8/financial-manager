package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.FamilyMapper;
import org.example.model.dto.FamilyDto;
import org.example.model.dto.PersonDto;
import org.example.service.FamilyService;
import org.example.util.ValidationDtoUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.UUID;

import static org.example.util.constant.InfoMessageConstant.WARNING_ADD_MEMBER_FAMILY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.WARNING_DELETE_FAMILY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.WARNING_LEAVE_FAMILY_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.WARNING_REMOVE_FAMILY_MESSAGE;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/api/V1/families")
@SessionAttributes("currentPersonDto")
@Tag(name = "Family Controller V1 MVC", description = "Меню семейных групп")
public class FamilyControllerV1 {

	private final FamilyService familyService;
	private final FamilyMapper familyMapper;

	@GetMapping
	@Operation(summary = "Меню семейных групп", description = "Отображение страницы меню семейных групп")
	public String familyMenu(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		model.addAttribute("currentPersonDto", currentPersonDto);
		return "menu/family/family-menu";
	}

	@GetMapping("/add")
	@Operation(summary = "Добавление семейной группы", description = "Отображение страницы добавления семейных групп")
	public String addFamilyPage(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		model.addAttribute("currentPersonDto", currentPersonDto);
		return "menu/family/family-add";
	}

	@PostMapping("/add")
	@Operation(summary = "Добавление семейной группы: отправка формы",
			   description = "Сохранение новой семейной группы")
	public String addFamily(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
							@ModelAttribute FamilyDto familyDto,
							Model model) {
		familyDto.setCreatorDto(currentPersonDto);
		//TODO ждем валидатор
		var warns = ValidationDtoUtil.validateAnnotation(familyDto);
		if (!warns.isEmpty()) {
			model.addAttribute("family", familyDto);
			model.addAttribute("warns", warns);
			return "menu/family/family-add";
		}
		familyService.save(familyDto);
		return "redirect:/api/V1/families";
	}

	@GetMapping("/exit")
	@Operation(summary = "Список семейных групп для выхода",
			   description = "Отображение страницы списка семейных групп для выхода")
	public String listFamilyForExit(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		findListFamiliesJoined(currentPersonDto, model);
		return "menu/family/family-exit";
	}

	@GetMapping("/exit/{familyId}")
	@Operation(summary = "Семейная группа выбрана для выхода",
			   description = "Отображение страницы выхода из выбранной семейной группы")
	public String selectingFamilyForExit(@PathVariable UUID familyId,
										 Model model) {
		var family = familyMapper.mapEntityToDtoLight(
				familyService.findByIdWithoutOwner(familyId));
		model.addAttribute("family", family);
		model.addAttribute("warningMessage", String.format(WARNING_LEAVE_FAMILY_MESSAGE, family.getFamilyName()));
		return "menu/family/family-exit";
	}

	@PostMapping("/exit")
	@Operation(summary = "Выход из выбранной семейной группы: подтверждение",
			   description = "Страница подтверждения выхода из выбранной семейной группы")
	public String exitFamily(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
							 @ModelAttribute FamilyDto familyDto) {
		familyService.exitFamily(familyDto, currentPersonDto);
		return "redirect:exit";
	}

	@GetMapping("/member")
	@Operation(summary = "Список семейных групп для добавления пользователя",
			   description = "Отображение страницы списка семейных групп для добавления пользователя")
	public String listFamilyForAddMember(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		findListFamilyByCreator(currentPersonDto, model);
		return "menu/family/family-add-member";
	}

	@GetMapping("/member/{familyId}")
	@Operation(summary = "Семейная группа выбрана для добавления пользователя",
			   description = "Отображение страницы добавления пользователя в выбранную семейную группу")
	public String selectingFamilyForAddMember(@PathVariable UUID familyId,
											  @SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
											  @ModelAttribute FamilyDto familyDto,
											  Model model) {
		var family = familyMapper.mapEntityToDtoLight(
				familyService.findById(familyId, currentPersonDto.getPersonId()));
		model.addAttribute("family", family);
		model.addAttribute("email", "");
		model.addAttribute("warningMessage", WARNING_ADD_MEMBER_FAMILY_MESSAGE);
		return "menu/family/family-add-member";
	}

	@PostMapping("/member")
	@Operation(summary = "Добавление пользователя в выбранную семейную группу: отправка формы",
			   description = "Страница добавления пользователя в выбранную семейную группу")
	public String addMemberFamily(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
								  @ModelAttribute FamilyDto familyDto,
								  @RequestParam String email,
								  Model model) {
		var warns = ValidationDtoUtil.validateAnnotation(email);
		//TODO ждем валидатор
		if (!warns.isEmpty()) {
			model.addAttribute("warns", warns);
			return "menu/family/family-add-member";
		}
		familyService.addMember(email, familyDto, currentPersonDto);
		return "redirect:member";
	}

	@GetMapping("/remove")
	@Operation(summary = "Список семейных групп для удаления пользователя",
			   description = "Отображение страницы списка семейных групп для удаления пользователя")
	public String listFamilyForRemoveMember(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
											Model model) {
		findListFamilyByCreator(currentPersonDto, model);
		return "menu/family/family-list-remove-member";
	}

	@GetMapping("/remove/{familyId}/members")
	@Operation(summary = "Список участников выбранной семейной группы для удаления",
			   description = "Отображение страницы списка участников для удаления из выбранной семейной группы")
	public String listMemberFamilyForRemove(@PathVariable UUID familyId,
											@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
											@ModelAttribute FamilyDto familyDto,
											Model model) {
		var family = familyMapper.mapEntityToDtoLight(
				familyService.findById(familyId, currentPersonDto.getPersonId()));
		model.addAttribute("family", family);
		findListMembers(currentPersonDto, familyDto, model);
		return "menu/family/family-remove-member";
	}

	@GetMapping("/remove/{familyId}/members/{personId}")
	@Operation(summary = "Участник семейной группы выбран для удаления",
			   description = "Отображение страницы подтверждения удаления участника из выбранной семейной группы")
	public String selectingMemberToRemoveFromFamily(@PathVariable UUID familyId,
													@PathVariable UUID personId,
													@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
													Model model) {
		var family = familyMapper.mapEntityToDtoLight(familyService.findById(familyId, currentPersonDto.getPersonId()));
		var member = familyService.findAllMembersExceptCurrent(family, currentPersonDto).stream()
								  .filter(m -> m.getPersonId().equals(personId))
								  .findFirst()
								  .orElseThrow();

		model.addAttribute("member", member);
		model.addAttribute("family", family);
		model.addAttribute("warningMessage",
						   String.format(WARNING_REMOVE_FAMILY_MESSAGE, member.getFullName(), family.getFamilyName()));
		return "menu/family/family-remove-member";
	}

	@PostMapping("/remove")
	@Operation(summary = "Удаление пользователя из выбранной семейной группы: подтверждение",
			   description = "Страница удаления пользователя из выбранной семейной группы")
	public String removeMemberFromFamily(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
										 @ModelAttribute PersonDto personDto,
										 FamilyDto familyDto,
										 Model model) {
		model.addAttribute("family", familyDto);
		familyService.removeMember(personDto, familyDto, currentPersonDto);
		return "redirect:remove";
	}

	@GetMapping("/update")
	@Operation(summary = "Список семейных групп для обновления",
			   description = "Отображение страницы списка семейных групп для обновления")
	public String listFamilyForUpdate(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		findListFamilyByCreator(currentPersonDto, model);
		return "menu/family/family-update";
	}

	@GetMapping("/update/{familyId}")
	@Operation(summary = "Семейная группа выбрана для обновления",
			   description = "Отображение страницы обновления выбранной семейной группы")
	public String selectingFamilyForUpdate(@PathVariable UUID familyId,
										   @SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
										   Model model) {
		var family = familyMapper.mapEntityToDtoLight(
				familyService.findById(familyId, currentPersonDto.getPersonId())
		);
		model.addAttribute("family", family);
		return "menu/family/family-update";
	}

	@PostMapping("/update")
	@Operation(summary = "Обновление выбранной семейной группы: отправка формы",
			   description = "Страница обновления выбранной семейной группы")
	public String updateFamily(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
							   @ModelAttribute FamilyDto familyDto,
							   Model model) {
		//TODO ждем валидатор
		var warns = ValidationDtoUtil.validateAnnotation(familyDto);
		if (!warns.isEmpty()) {
			model.addAttribute("warns", warns);
			return "menu/family/family-update";
		}
		familyDto.setCreatorDto(currentPersonDto);
		familyService.update(familyDto, currentPersonDto);
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Список семейных групп для удаления",
			   description = "Отображение страницы списка семейных групп для удаления")
	public String listFamilyForDelete(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									  Model model) {
		findListFamilyByCreator(currentPersonDto, model);
		return "menu/family/family-delete";
	}

	@GetMapping("/delete/{familyId}")
	@Operation(summary = "Семейная группа выбрана для удаление",
			   description = "Отображение страницы удаления выбранной семейной группы")
	public String selectingFamilyForDelete(@PathVariable UUID familyId,
										   @SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
										   Model model) {
		var family = familyMapper.mapEntityToDtoLight(
				familyService.findById(familyId, currentPersonDto.getPersonId())
		);
		model.addAttribute("family", family);
		model.addAttribute("warningMessage",
						   String.format(WARNING_DELETE_FAMILY_MESSAGE, family.getFamilyName()));
		return "menu/family/family-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление выбранной семейной группы: подтверждение",
			   description = "Страница подтверждения удаления выбранной семейной группы")
	public String deleteFamily(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
							   @ModelAttribute FamilyDto familyDto) {
		familyService.delete(familyDto, currentPersonDto);
		return "redirect:delete";
	}

	@GetMapping("/list")
	@Operation(summary = "Список семейных групп пользователя",
			   description = "Отображение страницы списка семейных групп пользователя")
	public String listFamilyByCreator(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		findListFamilyByCreator(currentPersonDto, model);
		return "menu/family/family-list";
	}

	@GetMapping("/joined")
	@Operation(summary = "Список семейных групп в которых состоит пользователь",
			   description = "Отображение страницы списка семейных групп в которых состоит пользователя")
	public String listFamilyJoined(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		findListFamiliesJoined(currentPersonDto, model);
		return "menu/family/family-list-joined";
	}

	private void findListFamilyByCreator(PersonDto currentPersonDto, Model model) {
		var families = familyService.findAllFamiliesByCreator(currentPersonDto);
		model.addAttribute("currentPersonDto", currentPersonDto);
		model.addAttribute("families", families);
	}

	private void findListFamiliesJoined(PersonDto currentPersonDto, Model model) {
		var families = familyService.findAll(currentPersonDto);
		model.addAttribute("currentPersonDto", currentPersonDto);
		model.addAttribute("families", families);
	}

	private void findListMembers(PersonDto currentPersonDto, FamilyDto familyDto, Model model) {
		var members = familyService.findAllMembersExceptCurrent(familyDto, currentPersonDto);
		model.addAttribute("currentPersonDto", currentPersonDto);
		model.addAttribute("members", members);
	}
}
