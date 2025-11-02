package org.example.http.handler.mvc;

import jakarta.servlet.http.HttpServletRequest;
import org.example.exception.EntityException;
import org.example.http.controller.annotation.ErrorReturnPath;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Profile("dev-mvc")
@ControllerAdvice(basePackages = "org.example.http.controller.mvc")
public class MvcControllerExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public String handleValidateDtoException(MethodArgumentNotValidException exception,
											 Model model,
											 HttpServletRequest request) {
		Map<String, List<String>> warns = new LinkedHashMap<>();
		exception.getBindingResult().getFieldErrors().forEach(
				fieldError -> warns.computeIfAbsent(fieldError.getField(), k -> new java.util.ArrayList<>())
								   .add(fieldError.getDefaultMessage()));
		model.addAttribute("warns", warns);
		var target = exception.getBindingResult().getTarget();
		if (target != null) {
			model.addAttribute(target.getClass().getSimpleName(), target);
		}
		var handlerEndpoint = request.getAttribute(HandlerMapping.BEST_MATCHING_HANDLER_ATTRIBUTE);
		if (handlerEndpoint instanceof HandlerMethod handlerMethod) {
			var errorReturnPath = AnnotatedElementUtils.findMergedAnnotation(handlerMethod.getMethod(),
																				   ErrorReturnPath.class);
			if (errorReturnPath != null) {
				return errorReturnPath.value();
			}
		}
		return "warns";
	}

	@ExceptionHandler(EntityException.class)
	public String handleServiceException(EntityException exception, Model model) {
		model.addAttribute("errorMessage", exception.getMessage());
		return "errors/error-message";
	}
}
