package org.example.http.controller.mvc;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.http.controller.annotation.ErrorReturnPath;
import org.example.mapper.TransactionMapper;
import org.example.model.dto.PersonDto;
import org.example.model.dto.TransactionDto;
import org.example.model.entity.CategoryType;
import org.example.service.CategoryService;
import org.example.service.TransactionService;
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

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_DELETE_TRANSACTION_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_EMPTY_LIST_CATEGORY_FOR_TRANSACTION;

@Slf4j
@Profile("dev-mvc")
@RequiredArgsConstructor
@Controller
@RequestMapping("/api/V1/transactions")
@Tag(name = "Transaction Controller MVC", description = "Меню транзакций")
public class TransactionControllerMvc extends BaseControllerMvc {

	private final TransactionService transactionService;
	private final TransactionMapper transactionMapper;
	private final CategoryService categoryService;

	@ModelAttribute("transaction")
	public TransactionDto addCreatorToDto(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
										  TransactionDto existingTransactionDto) {
		if (existingTransactionDto != null && existingTransactionDto.getCreatorDto() != null) {
			return existingTransactionDto;
		}
		var transactionDto = new TransactionDto();
		transactionDto.setCreatorDto(currentPersonDto);
		return transactionDto;
	}

	@GetMapping
	@Operation(summary = "Меню транзакций", description = "Отображение страницы меню транзакций")
	public String transactionMenu() {
		return "menu/transaction/transaction-menu";
	}

	@GetMapping("/add")
	@Operation(summary = "Добавление транзакции", description = "Отображение страницы добавления транзакции")
	public String addTransactionPage(@ModelAttribute("currentPersonDto") PersonDto currentPersonDto,
									 @RequestParam(value = "returnAfterCategory", required = false) String returnUrl,
									 Model model) {
		var categories = categoryService.findAllByCreatorAndType(CategoryType.EXPENSE);
		if (categories.isEmpty()) {
			log.warn("У пользователя '{}' отсутствуют категории, перенаправление на создание категории",
					 currentPersonDto.getFullName());
			model.addAttribute("warnMessage", WARNING_EMPTY_LIST_CATEGORY_FOR_TRANSACTION);
			return "redirect:/api/V1/categories/add";
		}
		model.addAttribute("categories", categories);
		model.addAttribute("returnAfterCategory", returnUrl);
		return "menu/transaction/transaction-add";
	}

	@ErrorReturnPath("menu/transaction/transaction-add")
	@PostMapping("/add")
	@Operation(summary = "Добавление транзакции: отправка формы", description = "Сохранение новой транзакции")
	public String addTransaction(@ModelAttribute @Validated TransactionDto transactionDto,
								 @RequestParam(value = "returnAfterCategory", required = false) String returnUrl,
								 Model model) {
		model.addAttribute("transaction", transactionDto);
		transactionService.save(transactionDto);
		if (returnUrl != null && !returnUrl.isEmpty()) {
			return "redirect:" + returnUrl;
		}
		return "redirect:/api/V1/transactions";
	}

	@GetMapping("/list")
	@Operation(summary = "Список транзакций пользователя",
			description = "Отображение страницы списка транзакций пользователя")
	public String listTransactions(Model model) {
		findListTransactions(model);
		return "menu/transaction/transaction-list";
	}

	@GetMapping("/update")
	@Operation(summary = "Список транзакций для обновления",
			description = "Отображение страницы списка транзакций для обновления")
	public String listTransactionForUpdate(Model model) {
		findListTransactions(model);
		return "menu/transaction/transaction-update";
	}

	@GetMapping("/update/{transactionId}")
	@Operation(summary = "Транзакция выбрана для обновления",
			description = "Отображение страницы обновления выбранной транзакции")
	public String selectingTransactionForUpdate(@PathVariable UUID transactionId, Model model) {
		var transactionDto = transactionMapper.mapEntityToDto(transactionService.findById(transactionId));
		findListCategoriesForTransactionAfterValidation(transactionDto, model);
		model.addAttribute("transaction", transactionDto);
		model.addAttribute("returnAfterCategory", "/api/V1/transactions/update/" + transactionId);
		return "menu/transaction/transaction-update";
	}

	@ErrorReturnPath("menu/transaction/transaction-update")
	@PostMapping("/update")
	@Operation(summary = "Обновление выбранной транзакции: отправка формы",
			description = "Обновление данных транзакции")
	public String updateTransaction(@RequestParam(value = "returnAfterCategory", required = false) String returnUrl,
									@ModelAttribute @Validated TransactionDto transactionDto) {
		transactionService.update(transactionDto);
		if (returnUrl != null && !returnUrl.isEmpty()) {
			return "redirect:" + returnUrl;
		}
		return "redirect:update";
	}

	@GetMapping("/delete")
	@Operation(summary = "Список транзакций для удаления",
			description = "Отображение страницы списка транзакций для удаления")
	public String listTransactionForDelete(Model model) {
		findListTransactions(model);
		return "menu/transaction/transaction-delete";
	}

	@GetMapping("/delete/{transactionId}")
	@Operation(summary = "Транзакция выбрана для удаления",
			description = "Отображение страницы удаления выбранной транзакции")
	public String selectingTransactionForDelete(@PathVariable UUID transactionId, Model model) {
		var transactionDto = transactionMapper.mapEntityToDto(transactionService.findById(transactionId));
		model.addAttribute("transaction", transactionDto);
		model.addAttribute("warningMessage", WARNING_DELETE_TRANSACTION_MESSAGE);
		return "menu/transaction/transaction-delete";
	}

	@PostMapping("/delete")
	@Operation(summary = "Удаление выбранной транзакции: подтверждение",
			description = "Страница подтверждения удаления выбранной транзакции")
	public String deleteTransaction(@ModelAttribute TransactionDto transactionDto) {
		transactionService.delete(transactionDto);
		return "redirect:delete";
	}

	private void findListTransactions(Model model) {
		var transactions = transactionService.findAll();
		model.addAttribute("transactions", transactions);
	}

	private void findListCategoriesForTransactionAfterValidation(TransactionDto transactionDto, Model model) {
		var categoryType = CategoryType.convretToCategoryType(transactionDto.getType());
		var categories = categoryService.findAllByCreatorAndType(categoryType);
		model.addAttribute("categories", categories);
	}
}
