package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.http.controller.annotation.ErrorReturnPath;
import org.example.mapper.FinancialGoalMapper;
import org.example.model.dto.FinancialGoalDto;
import org.example.model.dto.PersonDto;
import org.example.service.FinancialGoalService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_DELETE_FINANCIAL_GOAL_MESSAGE;

@Profile("dev-mvc")
@RequiredArgsConstructor
@Controller
@RequestMapping("/api/V1/financial-goals")
@Tag(name = "Financial Goal Controller MVC", description = "Меню долгосрочных финансовых целей")
public class FinancialGoalControllerMvc extends BaseControllerMvc {

	private final FinancialGoalService financialGoalService;
	private final FinancialGoalMapper financialGoalMapper;

	@ModelAttribute("financialGoal")
	public FinancialGoalDto addCreatorToDto(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
											FinancialGoalDto existingFinancialGoalDto) {
		if (existingFinancialGoalDto != null && existingFinancialGoalDto.getCreatorDto() != null) {
			return existingFinancialGoalDto;
		}
		var financialGoalDto = new FinancialGoalDto();
		financialGoalDto.setCreatorDto(currentPersonDto);
		return financialGoalDto;
	}

	@GetMapping
	@Operation(summary = "Меню финансовых целей", description = "Отображение страницы меню финансовых целей")
	public String financialGoalMenu() {
		return "menu/financialGoal/financial-goal-menu";
	}

	@GetMapping("/add")
	@Operation(summary = "Добавление финансовой цели",
			   description = "Отображение страницы добавления финансовой цели")
	public String addFinancialGoalPage() {
		return "menu/financialGoal/financial-goal-add";
	}

	@ErrorReturnPath("menu/financialGoal/financial-goal-add")
	@PostMapping("/add")
	@Operation(summary = "Добавление финансовой цели: отправка формы", description = "Сохранение новой финансовой цели")
	public String addFinancialGoal(@ModelAttribute @Validated FinancialGoalDto financialGoalDto, Model model) {
		model.addAttribute("financialGoal", financialGoalDto);
		financialGoalService.save(financialGoalDto);
		return "redirect:/api/V1/financial-goals";
	}

	@GetMapping("/list")
	@Operation(summary = "Список финансовых целей пользователя",
			   description = "Отображение страницы списка финансовых целей пользователя")
	public String listFinancialGoals(Model model) {
		findListFinancialGoal(model);
		return "menu/financialGoal/financial-goal-list";
	}

	@GetMapping("/update")
	@Operation(summary = "Список финансовых целей для обновления",
			   description = "Отображение страницы списка финансовых целей для обновления")
	public String listFinancialGoalForUpdate(Model model) {
		findListFinancialGoal(model);
		return "menu/financialGoal/financial-goal-update";
	}

	@GetMapping("/update/{financialGoalId}")
	@Operation(summary = "Финансовая цель выбрана для обновления",
			   description = "Отображение страницы обновления выбранной финансовой цели")
	public String selectingFinancialGoalForUpdate(@PathVariable UUID financialGoalId, Model model) {
		var financialGoalDto = financialGoalMapper.mapEntityToDto(financialGoalService.findById(financialGoalId));
		model.addAttribute("financialGoal", financialGoalDto);
		return "menu/financialGoal/financial-goal-update";
	}

	@ErrorReturnPath("menu/financialGoal/financial-goal-update")
	@PostMapping("/update")
	@Operation(summary = "Обновление выбранной финансовой цели: отправка формы",
			   description = "Страница обновления выбранной финансовой цели")
	public String updateFinancialGoal(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
									  @ModelAttribute @Validated FinancialGoalDto financialGoalDto) {
		financialGoalService.update(financialGoalDto);
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Список финансовых целей для удаления",
			   description = "Отображение страницы списка финансовых целей для удаления")
	public String listFinancialGoalForDelete(Model model) {
		findListFinancialGoal(model);
		return "menu/financialGoal/financial-goal-delete";
	}

	@GetMapping("/delete/{financialGoalId}")
	@Operation(summary = "Финансовая цель выбрана для удаление",
			   description = "Отображение страницы удаления выбранной финансовой цели")
	public String selectingFinancialGoalForDelete(@PathVariable UUID financialGoalId, Model model) {
		var financialGoalDto = financialGoalMapper.mapEntityToDto(financialGoalService.findById(financialGoalId));
		model.addAttribute("financialGoal", financialGoalDto);
		model.addAttribute("warningMessage", WARNING_DELETE_FINANCIAL_GOAL_MESSAGE);
		return "menu/financialGoal/financial-goal-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление выбранной финансовой цели: подтверждение",
			   description = "Страница подтверждения удаления выбранной финансовой цели")
	public String deleteFinancialGoal(@ModelAttribute FinancialGoalDto financialGoalDto) {
		financialGoalService.delete(financialGoalDto);
		return "redirect:delete";
	}

	private void findListFinancialGoal(Model model) {
		var financialGoals = financialGoalService.findAll();
		model.addAttribute("financialGoals", financialGoals);
	}
}
