package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.http.controller.annotation.ErrorReturnPath;
import org.example.mapper.CategoryMapper;
import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.CategoryType;
import org.example.model.entity.TransactionType;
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
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.UUID;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_DELETE_CATEGORY_MESSAGE;

@Profile("dev-mvc")
@RequiredArgsConstructor
@Controller
@RequestMapping("/api/V1/categories")
@Tag(name = "Category Controller MVC", description = "Меню категорий")
public class CategoryControllerMvc extends BaseControllerMvc {

	private final CategoryService categoryService;
	private final CategoryMapper categoryMapper;

	@ModelAttribute("category")
	public CategoryDto addCreatorToDto(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
									   CategoryDto existingCategoryDto) {
		if (existingCategoryDto != null && existingCategoryDto.getCreatorDto() != null) {
			return existingCategoryDto;
		}
		var categoryDto = new CategoryDto();
		categoryDto.setCreatorDto(currentPersonDto);
		return categoryDto;
	}

	@GetMapping
	@Operation(summary = "Меню категорий", description = "Отображение страницы меню категорий")
	public String categoryMenu() {
		return "menu/category/category-menu";
	}

	@GetMapping("/add")
	@Operation(summary = "Добавление категории", description = "Отображение страницы добавления категории")
	public String addCategoryPage(@RequestParam(value = "returnAfterCategory", required = false) String returnUrl,
								  Model model) {
		model.addAttribute("returnAfterCategory", returnUrl);
		return "menu/category/category-add";
	}

	@ErrorReturnPath("menu/category/category-add")
	@PostMapping("/add")
	@Operation(summary = "Добавление категории: отправка формы", description = "Сохранение новой категории")
	public String addCategory(@ModelAttribute @Validated CategoryDto categoryDto,
							  @RequestParam(value = "returnAfterCategory", required = false) String returnUrl,
							  Model model) {
		model.addAttribute("category", categoryDto);
		categoryService.save(categoryDto);
		if (returnUrl != null && !returnUrl.isEmpty()) {
			return "redirect:" + returnUrl;
		}
		return "redirect:/api/V1/categories";
	}

	@GetMapping("/list")
	@Operation(summary = "Список категорий пользователя", description = "Отображение страницы списка категорий")
	public String listCategories(Model model) {
		findListCategories(model);
		return "menu/category/category-list";
	}

	@GetMapping("/update")
	@Operation(summary = "Список категорий для обновления",
			description = "Отображение страницы списка категорий для обновления")
	public String listCategoriesForUpdate(Model model) {
		findListCategories(model);
		return "menu/category/category-update";
	}

	@GetMapping("/update/{categoryId}")
	@Operation(summary = "Категория выбрана для обновления",
			description = "Отображение страницы обновления выбранной категории")
	public String selectingCategoryForUpdate(@PathVariable UUID categoryId, Model model) {
		var categoryDto = categoryMapper.mapEntityToDto(categoryService.findById(categoryId));
		model.addAttribute("category", categoryDto);
		return "menu/category/category-update";
	}

	@ErrorReturnPath("menu/category/category-update")
	@PostMapping("/update")
	@Operation(summary = "Обновление выбранной категории: отправка формы",
			description = "Страница обновления выбранной категории")
	public String updateCategory(@ModelAttribute @Validated CategoryDto categoryDto) {
		categoryService.update(categoryDto);
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Список категорий для удаления",
			description = "Отображение страницы списка категорий для удаления")
	public String listCategoriesForDelete(Model model) {
		findListCategories(model);
		return "menu/category/category-delete";
	}

	@GetMapping("/delete/{categoryId}")
	@Operation(summary = "Категория выбрана для удаления",
			description = "Отображение страницы удаления выбранной категории")
	public String selectingCategoryForDelete(@PathVariable UUID categoryId, Model model) {
		var categoryDto = categoryMapper.mapEntityToDto(categoryService.findById(categoryId));
		model.addAttribute("category", categoryDto);
		model.addAttribute("warningMessage", WARNING_DELETE_CATEGORY_MESSAGE);
		return "menu/category/category-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление выбранной категории: подтверждение",
			description = "Страница подтверждения удаления выбранной категории")
	public String deleteCategory(@ModelAttribute CategoryDto categoryDto) {
		categoryService.delete(categoryDto);
		return "redirect:delete";
	}

	private void findListCategories(Model model) {
		var categories = categoryService.findAll();
		model.addAttribute("categories", categories);
	}

	@ResponseBody
	@GetMapping("/type/{type}")
	@Operation(summary = "Получение категорий по типу",
			description = "Отображение JSON список категорий пользователя по типу транзакции")
	public List<CategoryDto> findListCategoriesByType(@PathVariable TransactionType type) {
		var categoryType = CategoryType.convretToCategoryType(type);
		return categoryService.findAllByCreatorAndType(categoryType);
	}
}
