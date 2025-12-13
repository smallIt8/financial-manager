package org.example.security.filter.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exception.ErrorInfo;
import org.example.security.service.JwtBlacklistSecurityService;
import org.example.security.service.JwtSecurityService;
import org.example.security.service.PersonSecurityService;
import org.springframework.context.annotation.Profile;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static org.example.exception.constant.message.InfoMessageConstant.INFO_TOKEN_IS_INVALID_MESSAGE;
import static org.example.exception.constant.message.InfoMessageConstant.INFO_TOKEN_ON_BLACK_LIST_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Profile("dev-rest")
@Component
public class SecurityJwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtBlacklistSecurityService jwtBlacklistSecurityService;
	private final JwtSecurityService jwtSecurityService;
	private final PersonSecurityService personSecurityService;
	private final ObjectMapper objectMapper;

	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request,
									@NonNull HttpServletResponse response,
									@NonNull FilterChain filterChain) throws IOException {
		try {
			var authHeader = request.getHeader("Authorization");
			if (authHeader != null && authHeader.startsWith("Bearer ")) {
				var token = authHeader.substring(7);
				if (jwtBlacklistSecurityService.isBlacklisted(token)) {
					returnError(response,
								HttpServletResponse.SC_UNAUTHORIZED, INFO_TOKEN_ON_BLACK_LIST_MESSAGE,
								getClass());
					return;
				}
				var username = jwtSecurityService.extractUserName(token);
				if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
					var userDetails = personSecurityService.loadUserByUsername(username);
					if (jwtSecurityService.isTokenValid(token, userDetails)) {
						var authToken = new UsernamePasswordAuthenticationToken(
								userDetails,
								null,
								userDetails.getAuthorities());
						SecurityContextHolder.getContext().setAuthentication(authToken);
					} else {
						returnError(response,
									HttpServletResponse.SC_UNAUTHORIZED, INFO_TOKEN_IS_INVALID_MESSAGE,
									getClass());
						return;
					}
				}
			}
			filterChain.doFilter(request, response);
		} catch (Exception exception) {
			returnError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, exception.getMessage(), getClass());
		}
	}

	private void returnError(HttpServletResponse response,
							 int status,
							 String message,
							 Class<?> exceptionClass) throws IOException {
		log.error("Ошибка аутентификации JWT: status '{}', message '{}', exceptionClass '{}'",
				  status,
				  message,
				  exceptionClass.getSimpleName());
		response.setStatus(status);
		response.setContentType("application/json;charset=UTF-8");
		response.getWriter().write(objectMapper.writeValueAsString(ErrorInfo.builder()
																			.message(message)
																			.errorCode(status)
																			.exception(exceptionClass.getSimpleName())
																			.build()));
	}
}
