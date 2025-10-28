package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.TransactionMapper;
import org.example.model.dto.PersonDto;
import org.example.model.dto.TransactionDto;
import org.example.model.entity.CategoryType;
import org.example.service.CategoryService;
import org.example.service.TransactionService;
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

import static org.example.util.constant.InfoMessageConstant.WARNING_DELETE_TRANSACTION_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.WARNING_EMPTY_LIST_CATEGORY_FOR_TRANSACTION;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/api/V1/transactions")
@SessionAttributes("currentPersonDto")
@Tag(name = "Transaction Controller V1 MVC", description = "Меню транзакций")
public class TransactionControllerV1 {

	private final TransactionService transactionService;
	private final TransactionMapper transactionMapper;
	private final CategoryService categoryService;

	@GetMapping
	@Operation(summary = "Меню транзакций", description = "Отображение страницы меню транзакций")
	public String transactionMenu(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		model.addAttribute("currentPersonDto", currentPersonDto);
		return "menu/transaction/transaction-menu";
	}

	@GetMapping("/add")
	@Operation(summary = "Добавление транзакции", description = "Отображение страницы добавления транзакции")
	public String addTransactionPage(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									 HttpSession session,
									 Model model) {
		var categories = categoryService.findAllByCreatorAndType(currentPersonDto, CategoryType.EXPENSE);
		if (categories.isEmpty()) {
			log.warn("У пользователя '{}' отсутствуют категории, перенаправление на создание категории",
					 currentPersonDto.getFullName());
			session.setAttribute("returnAfterCategory", "/api/V1/transactions/add");
			model.addAttribute("warnMessage", WARNING_EMPTY_LIST_CATEGORY_FOR_TRANSACTION);
			return "redirect:/api/V1/categories/add";
		}
		model.addAttribute("categories", categories);
		model.addAttribute("currentPersonDto", currentPersonDto);
		return "menu/transaction/transaction-add";
	}

	@PostMapping("/add")
	@Operation(summary = "Добавление транзакции: отправка формы", description = "Сохранение новой транзакции")
	public String addTransaction(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
								 @ModelAttribute TransactionDto transactionDto,
								 Model model) {
		transactionDto.setCreatorDto(currentPersonDto);
		//TODO ждем валидатор
		var warns = ValidationDtoUtil.validateAnnotation(transactionDto);
		if (!warns.isEmpty()) {
			model.addAttribute("transaction", transactionDto);
			model.addAttribute("warns", warns);
			findListCategoriesForTransactionAfterValidation(model, transactionDto, currentPersonDto);
			return "menu/transaction/transaction-add";
		}
		transactionService.save(transactionDto);
		return "redirect:/api/V1/transactions";
	}

	@GetMapping("/list")
	@Operation(summary = "Список транзакций пользователя",
			   description = "Отображение страницы списка транзакций пользователя")
	public String listTransactions(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto, Model model) {
		findListTransactions(currentPersonDto, model);
		return "menu/transaction/transaction-list";
	}

	@GetMapping("/update")
	@Operation(summary = "Список транзакций для обновления",
			   description = "Отображение страницы списка транзакций для обновления")
	public String listTransactionForUpdate(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
										   Model model) {
		findListTransactions(currentPersonDto, model);
		return "menu/transaction/transaction-update";
	}

	@GetMapping("/update/{transactionId}")
	@Operation(summary = "Транзакция выбрана для обновления",
			   description = "Отображение страницы обновления выбранной транзакции")
	public String selectingTransactionForUpdate(@PathVariable UUID transactionId,
												@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
												HttpSession session,
												Model model) {
		var transactionDto = transactionMapper.mapEntityToDto(
				transactionService.findById(transactionId, currentPersonDto.getPersonId())
		);
		findListCategoriesForTransactionAfterValidation(model, transactionDto, currentPersonDto);
		session.setAttribute("returnAfterCategory", "/api/V1/transactions/update/" + transactionId);
		model.addAttribute("transaction", transactionDto);
		model.addAttribute("currentPersonDto", currentPersonDto);
		return "menu/transaction/transaction-update";
	}

	@PostMapping("/update")
	@Operation(summary = "Обновление выбранной транзакции: отправка формы",
			   description = "Обновление данных транзакции")
	public String updateTransaction(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									@ModelAttribute TransactionDto transactionDto,
									Model model) {
		//TODO ждем валидатор
		var warns = ValidationDtoUtil.validateAnnotation(transactionDto);
		if (!warns.isEmpty()) {
			model.addAttribute("warns", warns);
			findListCategoriesForTransactionAfterValidation(model, transactionDto, currentPersonDto);
			return "menu/transaction/transaction-update";
		}
		transactionDto.setCreatorDto(currentPersonDto);
		transactionService.update(transactionDto, currentPersonDto);
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Список транзакций для удаления",
			   description = "Отображение страницы списка транзакций для удаления")
	public String listTransactionForDelete(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
										   Model model) {
		findListTransactions(currentPersonDto, model);
		return "menu/transaction/transaction-delete";
	}

	@GetMapping("/delete/{transactionId}")
	@Operation(summary = "Транзакция выбрана для удаления",
			   description = "Отображение страницы удаления выбранной транзакции")
	public String selectingTransactionForDelete(@PathVariable UUID transactionId,
												@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
												Model model) {
		var transactionDto = transactionMapper.mapEntityToDto(
				transactionService.findById(transactionId, currentPersonDto.getPersonId())
		);
		model.addAttribute("transaction", transactionDto);
		model.addAttribute("warningMessage", WARNING_DELETE_TRANSACTION_MESSAGE);
		return "menu/transaction/transaction-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление выбранной транзакции: подтверждение",
			   description = "Страница подтверждения удаления выбранной транзакции")
	public String deleteTransaction(@SessionAttribute("currentPersonDto") PersonDto currentPersonDto,
									@ModelAttribute TransactionDto transactionDto) {
		transactionService.delete(transactionDto, currentPersonDto);
		return "redirect:delete";
	}

	private void findListTransactions(PersonDto currentPersonDto, Model model) {
		var transactions = transactionService.findAll(currentPersonDto);
		model.addAttribute("currentPersonDto", currentPersonDto);
		model.addAttribute("transactions", transactions);
	}

	private void findListCategoriesForTransactionAfterValidation(Model model,
																 TransactionDto transactionDto,
																 PersonDto currentPersonDto) {
		var categoryType = CategoryType.valueOf(transactionDto.getType().name());
		var categories = categoryService.findAllByCreatorAndType(currentPersonDto, categoryType);
		model.addAttribute("categories", categories);
	}
}
