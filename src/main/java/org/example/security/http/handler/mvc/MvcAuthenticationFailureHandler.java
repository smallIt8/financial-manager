package org.example.security.http.handler.mvc;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_USER_NAME_OR_PASSWORD_MESSAGE;

@Profile("dev-mvc")
@Component
public class MvcAuthenticationFailureHandler implements AuthenticationFailureHandler {

	@Override
	public void onAuthenticationFailure(HttpServletRequest request,
										HttpServletResponse response,
										AuthenticationException exception) throws IOException {
		Map<String, String> warns = new HashMap<>();

		if (exception instanceof UsernameNotFoundException) {
			warns.put("userName", exception.getMessage());
		} else if (exception instanceof BadCredentialsException) {
			warns.put("password", WARNING_ENTER_USER_NAME_OR_PASSWORD_MESSAGE);
		} else {
			warns.put("password", exception.getMessage());
		}
		request.getSession().setAttribute("warns", warns);
		response.sendRedirect(request.getContextPath() + "/api/V1/starts/logins");
	}
}
