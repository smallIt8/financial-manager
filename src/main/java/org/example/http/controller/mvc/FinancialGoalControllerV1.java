package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.mapper.FinancialGoalMapper;
import org.example.model.dto.FinancialGoalDto;
import org.example.model.dto.PersonDto;
import org.example.service.FinancialGoalService;
import org.example.util.ValidationDtoUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.UUID;

import static org.example.util.constant.InfoMessageConstant.WARNING_DELETE_FINANCIAL_GOAL_MESSAGE;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/V1/financial-goals")
@SessionAttributes("currentPersonDto")
@Tag(name = "Financial Goal Controller V1 MVC", description = "Меню долгосрочных финансовых целей")
public class FinancialGoalControllerV1 {

	private final FinancialGoalService financialGoalService;
	private final FinancialGoalMapper financialGoalMapper;

	@GetMapping
	@Operation(summary = "Меню финансовых целей", description = "Отображение страницы меню финансовых целей")
	public String financialGoalMenu(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									Model model) {
		model.addAttribute("currentPersonDto", currentPersonDto);
		return "menu/financialGoal/financial-goal-menu";
	}

	@GetMapping("/add")
	@Operation(summary = "Добавление финансовой цели",
			   description = "Отображение страницы добавления финансовой цели")
	public String addFinancialGoalPage(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									   Model model) {
		model.addAttribute("currentPersonDto", currentPersonDto);
		return "menu/financialGoal/financial-goal-add";
	}

	@PostMapping("/add")
	@Operation(summary = "Добавление семейной группы: отправка формы", description = "Сохранение новой финансовой цели")
	public String addFinancialGoal(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
								   @ModelAttribute FinancialGoalDto financialGoalDto,
								   Model model) {
		financialGoalDto.setCreatorDto(currentPersonDto);
		//TODO ждем валидатор
		var warns = ValidationDtoUtil.validateAnnotation(financialGoalDto);
		if (!warns.isEmpty()) {
			model.addAttribute("financialGoal", financialGoalDto);
			model.addAttribute("warns", warns);
			return "menu/financialGoal/financial-goal-add";
		}
		financialGoalService.save(financialGoalDto);
		return "redirect:/api/V1/financial-goals";
	}

	@GetMapping("/list")
	@Operation(summary = "Список финансовых целей пользователя",
			   description = "Отображение страницы списка финансовых целей пользователя")
	public String listFinancialGoals(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									 Model model) {
		findListFinancialGoal(currentPersonDto, model);
		return "menu/financialGoal/financial-goal-list";
	}

	@GetMapping("/update")
	@Operation(summary = "Список финансовых целей для обновления",
			   description = "Отображение страницы списка финансовых целей для обновления")
	public String listFinancialGoalForUpdate(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
											 Model model) {
		findListFinancialGoal(currentPersonDto, model);
		return "menu/financialGoal/financial-goal-update";
	}

	@GetMapping("/update/{financialGoalId}")
	@Operation(summary = "Финансовая цель выбрана для обновления",
			   description = "Отображение страницы обновления выбранной финансовой цели")
	public String selectingFinancialGoalForUpdate(@PathVariable UUID financialGoalId,
												  @SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
												  Model model) {
		var financialGoalDto = financialGoalMapper.mapEntityToDto(
				financialGoalService.findById(financialGoalId, currentPersonDto.getPersonId())
		);
		model.addAttribute("financialGoal", financialGoalDto);
		return "menu/financialGoal/financial-goal-update";
	}

	@PostMapping("/update")
	@Operation(summary = "Обновление выбранной финансовой цели: отправка формы",
			   description = "Страница обновления выбранной финансовой цели")
	public String updateFinancialGoal(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									  @ModelAttribute FinancialGoalDto financialGoalDto,
									  Model model) {
		//TODO ждем валидатор
		var warns = ValidationDtoUtil.validateAnnotation(financialGoalDto);
		if (!warns.isEmpty()) {
			model.addAttribute("warns", warns);
			return "menu/financialGoal/financial-goal-update";
		}
		financialGoalDto.setCreatorDto(currentPersonDto);
		financialGoalService.update(financialGoalDto, currentPersonDto);
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Список финансовых целей для удаления",
			   description = "Отображение страницы списка финансовых целей для удаления")
	public String listFinancialGoalForDelete(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
											 Model model) {
		findListFinancialGoal(currentPersonDto, model);
		return "menu/financialGoal/financial-goal-delete";
	}

	@GetMapping("/delete/{financialGoalId}")
	@Operation(summary = "Финансовая цель выбрана для удаление",
			   description = "Отображение страницы удаления выбранной финансовой цели")
	public String selectingFinancialGoalForDelete(@PathVariable UUID financialGoalId,
												  @SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
												  Model model) {
		var financialGoalDto = financialGoalMapper.mapEntityToDto(
				financialGoalService.findById(financialGoalId, currentPersonDto.getPersonId())
		);
		model.addAttribute("financialGoal", financialGoalDto);
		model.addAttribute("warningMessage", WARNING_DELETE_FINANCIAL_GOAL_MESSAGE);
		return "menu/financialGoal/financial-goal-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление выбранной финансовой цели: подтверждение",
			   description = "Страница подтверждения удаления выбранной финансовой цели")
	public String deleteFinancialGoal(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									  @ModelAttribute FinancialGoalDto financialGoalDto) {
		financialGoalService.delete(financialGoalDto, currentPersonDto);
		return "redirect:delete";
	}

	private void findListFinancialGoal(PersonDto currentPersonDto, Model model) {
		var financialGoals = financialGoalService.findAll(currentPersonDto);
		model.addAttribute("currentPersonDto", currentPersonDto);
		model.addAttribute("financialGoals", financialGoals);
	}
}
