package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.mapper.CategoryMapper;
import org.example.model.dto.CategoryDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.CategoryType;
import org.example.model.entity.TransactionType;
import org.example.service.CategoryService;
import org.example.util.ValidationDtoUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;
import java.util.UUID;

import static org.example.util.constant.InfoMessageConstant.WARNING_DELETE_CATEGORY_MESSAGE;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/V1/categories")
@SessionAttributes("currentPersonDto")
@Tag(name = "Category Controller V1 MVC", description = "Меню категорий")
public class CategoryControllerV1 {

	private final CategoryService categoryService;
	private final CategoryMapper categoryMapper;

	@GetMapping
	@Operation(summary = "Меню категорий", description = "Отображение страницы меню категорий")
	public String categoryMenu(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
							   Model model) {
		model.addAttribute("currentPersonDto", currentPersonDto);
		return "menu/category/category-menu";
	}

	@GetMapping("/add")
	@Operation(summary = "Добавление категории", description = "Отображение страницы добавления категории")
	public String addCategoryPage(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
								  HttpSession session,
								  Model model) {
		model.addAttribute("currentPersonDto", currentPersonDto);
		String returnUrl = (String) session.getAttribute("returnAfterCategory");
		model.addAttribute("returnAfterCategory", returnUrl);
		if (returnUrl != null) {
			return "redirect:" + returnUrl;
		}
		return "menu/category/category-add";
	}

	@PostMapping("/add")
	@Operation(summary = "Добавление категории: отправка формы", description = "Сохранение новой категории")
	public String addCategory(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
							  @ModelAttribute CategoryDto categoryDto,
							  HttpSession session,
							  Model model) {
		categoryDto.setCreatorDto(currentPersonDto);
		//TODO ждем валидатор
		var warns = ValidationDtoUtil.validateAnnotation(categoryDto);
		if (!warns.isEmpty()) {
			model.addAttribute("category", categoryDto);
			model.addAttribute("warns", warns);
			return "menu/category/category-add";
		}
		categoryService.save(categoryDto);
		//TODO ждем spring security
		String returnUrl = (String) session.getAttribute("returnAfterCategory");
		session.removeAttribute("returnAfterCategory");
		if (returnUrl != null) {
			return "redirect:" + returnUrl;
		}
		return "redirect:/api/V1/categories";
	}

	@GetMapping("/list")
	@Operation(summary = "Список категорий пользователя", description = "Отображение страницы списка категорий")
	public String listCategories(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
								 Model model) {
		findListCategories(currentPersonDto, model);
		return "menu/category/category-list";
	}

	@GetMapping("/update")
	@Operation(summary = "Список категорий для обновления",
			   description = "Отображение страницы списка категорий для обновления")
	public String listCategoriesForUpdate(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
										  Model model) {
		findListCategories(currentPersonDto, model);
		return "menu/category/category-update";
	}

	@GetMapping("/update/{categoryId}")
	@Operation(summary = "Категория выбрана для обновления",
			   description = "Отображение страницы обновления выбранной категории")
	public String selectingCategoryForUpdate(@PathVariable UUID categoryId,
											 @SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
											 Model model) {
		var categoryDto = categoryMapper.mapEntityToDto(
				categoryService.findById(categoryId, currentPersonDto.getPersonId())
		);
		model.addAttribute("category", categoryDto);
		return "menu/category/category-update";
	}

	@PostMapping("/update")
	@Operation(summary = "Обновление выбранной категории: отправка формы",
			   description = "Страница обновления выбранной категории")
	public String updateCategory(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
								 @ModelAttribute CategoryDto categoryDto,
								 Model model) {
		//TODO ждем валидатор
		var warns = ValidationDtoUtil.validateAnnotation(categoryDto);
		if (!warns.isEmpty()) {
			model.addAttribute("warns", warns);
			return "menu/category/category-update";
		}
		categoryDto.setCreatorDto(currentPersonDto);
		categoryService.update(categoryDto, currentPersonDto);
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Список категорий для удаления",
			   description = "Отображение страницы списка категорий для удаления")
	public String listCategoriesForDelete(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
										  Model model) {
		findListCategories(currentPersonDto, model);
		return "menu/category/category-delete";
	}

	@GetMapping("/delete/{categoryId}")
	@Operation(summary = "Категория выбрана для удаления",
			   description = "Отображение страницы удаления выбранной категории")
	public String selectingCategoryForDelete(@PathVariable UUID categoryId,
											 @SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
											 Model model) {
		var categoryDto = categoryMapper.mapEntityToDto(
				categoryService.findById(categoryId, currentPersonDto.getPersonId())
		);
		model.addAttribute("category", categoryDto);
		model.addAttribute("warningMessage", WARNING_DELETE_CATEGORY_MESSAGE);
		return "menu/category/category-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление выбранной категории: подтверждение",
			   description = "Страница подтверждения удаления выбранной категории")
	public String deleteCategory(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
								 @ModelAttribute CategoryDto categoryDto) {
		categoryService.delete(categoryDto, currentPersonDto);
		return "redirect:delete";
	}

	private void findListCategories(PersonDto currentPersonDto, Model model) {
		var categories = categoryService.findAll(currentPersonDto);
		model.addAttribute("currentPersonDto", currentPersonDto);
		model.addAttribute("categories", categories);
	}

	@ResponseBody
	@GetMapping("/type/{type}")
	@Operation(summary = "Получение категорий по типу",
			   description = "Отображение JSON список категорий пользователя по типу транзакции")
	public List<CategoryDto> findListCategoriesByType(@PathVariable TransactionType type,
													  @SessionAttribute("currentPersonDto") PersonDto currentPersonDto) {
		var categoryType = CategoryType.valueOf(type.name());
		return categoryService.findAllByCreatorAndType(currentPersonDto, categoryType);
	}
}
