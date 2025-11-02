package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.http.controller.annotation.ErrorReturnPath;
import org.example.mapper.BudgetMapper;
import org.example.model.dto.BudgetDto;
import org.example.model.dto.PersonDto;
import org.example.service.BudgetService;
import org.example.service.CategoryService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_DELETE_BUDGET_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_EMPTY_LIST_CATEGORY_FOR_BUDGET;

@Slf4j
@Profile("dev-mvc")
@RequiredArgsConstructor
@Controller
@RequestMapping("/api/V1/budgets")
@Tag(name = "Budget Controller MVC", description = "Меню бюджетов")
public class BudgetControllerMvc extends BaseControllerMvc{

	private final BudgetService budgetService;
	private final BudgetMapper budgetMapper;
	private final CategoryService categoryService;

	@ModelAttribute("budget")
	public BudgetDto addCreatorToDto(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
									   BudgetDto existingBudgetDto) {
		if (existingBudgetDto != null && existingBudgetDto.getCreatorDto() != null) {
			return existingBudgetDto;
		}
		var budgetDto = new BudgetDto();
		budgetDto.setCreatorDto(currentPersonDto);
		return budgetDto;
	}

	@GetMapping
	@Operation(summary = "Меню бюджетов", description = "Отображение страницы меню бюджетов")
	public String budgetMenu() {
		return "menu/budget/budget-menu";
	}

	@GetMapping("/add")
	@Operation(summary = "Добавление бюджета", description = "Отображение страницы добавления бюджета")
	public String addBudgetPages(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
								 @RequestParam(value = "returnAfterCategory", required = false) String returnUrl,
								 Model model) {
		var categories = categoryService.findAllByCreatorAndExpenseType();
		if (categories.isEmpty()) {
			log.warn("У пользователя '{}' отсутствуют расходные категории, перенаправление на создание категории",
					 currentPersonDto.getFullName());
			model.addAttribute("warnMessage", WARNING_EMPTY_LIST_CATEGORY_FOR_BUDGET);
			return "redirect:/api/V1/categories/add";
		}
		model.addAttribute("categories", categories);
		model.addAttribute("returnAfterCategory", returnUrl);
		return "menu/budget/budget-add";
	}

	@ErrorReturnPath("menu/budget/budget-add")
	@PostMapping("/add")
	@Operation(summary = "Добавление бюджета: отправка формы", description = "Сохранение нового бюджета")
	public String addBudget(@ModelAttribute @Validated BudgetDto budgetDto,
							@RequestParam(value = "returnAfterCategory", required = false) String returnUrl,
							Model model) {
		model.addAttribute("budget", budgetDto);
		budgetService.save(budgetDto);
		if (returnUrl != null && !returnUrl.isEmpty()) {
			return "redirect:" + returnUrl;
		}
		return "redirect:/api/V1/budgets";
	}

	@GetMapping("/list")
	@Operation(summary = "Список бюджетов пользователя",
			description = "Отображение страницы списка бюджетов пользователя")
	public String listBudgets(Model model) {
		findListBudgets(model);
		return "menu/budget/budget-list";
	}

	@GetMapping("/update")
	@Operation(summary = "Список бюджетов для обновления",
			description = "Отображение страницы списка бюджетов для обновления")
	public String listBudgetForUpdate(Model model) {
		findListBudgets(model);
		return "menu/budget/budget-update";
	}

	@GetMapping("/update/{budgetId}")
	@Operation(summary = "Бюджет выбран для обновления",
			description = "Отображение страницы обновления выбранного бюджета")
	public String selectingBudgetForUpdate(@PathVariable UUID budgetId, Model model) {
		var budgetDto = budgetMapper.mapEntityToDto(budgetService.findById(budgetId));
		findListExpenseCategories(model);
		model.addAttribute("budget", budgetDto);
		model.addAttribute("returnAfterCategory", "/api/V1/budgets/update/" + budgetId);
		return "menu/budget/budget-update";
	}

	@ErrorReturnPath("menu/budget/budget-update")
	@PostMapping("/update")
	@Operation(summary = "Обновление выбранного бюджета: отправка формы", description = "Обновление данных бюджета")
	public String updateBudget(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
							   @RequestParam(value = "returnAfterCategory", required = false) String returnUrl,
							   @ModelAttribute @Validated BudgetDto budgetDto) {
		budgetService.update(budgetDto);
		if (returnUrl != null && !returnUrl.isEmpty()) {
			return "redirect:" + returnUrl;
		}
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Список бюджетов для удаления",
			description = "Отображение страницы списка бюджетов для удаления")
	public String listBudgetForDelete(Model model) {
		findListBudgets(model);
		return "menu/budget/budget-delete";
	}

	@GetMapping("/delete/{budgetId}")
	@Operation(summary = "Бюджет выбран для удаления",
			description = "Отображение страницы удаления выбранного бюджета")
	public String selectingBudgetForDelete(@PathVariable UUID budgetId, Model model) {
		var budgetDto = budgetMapper.mapEntityToDto(budgetService.findById(budgetId));
		model.addAttribute("budget", budgetDto);
		model.addAttribute("warningMessage", WARNING_DELETE_BUDGET_MESSAGE);
		return "menu/budget/budget-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление выбранного бюджета: подтверждение",
			description = "Страница подтверждения удаления выбранного бюджета")
	public String deleteBudget(@ModelAttribute BudgetDto budgetDto) {
		budgetService.delete(budgetDto);
		return "redirect:delete";
	}

	private void findListBudgets(Model model) {
		var budgets = budgetService.findAll();
		model.addAttribute("budgets", budgets);
	}

	private void findListExpenseCategories(Model model) {
		var categories = categoryService.findAllByCreatorAndExpenseType();
		model.addAttribute("categories", categories);
	}
}
