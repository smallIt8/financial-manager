package org.example.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.experimental.UtilityClass;
import org.example.model.dto.PersonDto;

import java.io.IOException;

import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_PERSON_SESSION_MESSAGE;

@UtilityClass
public class ServletSessionUtil {

	public static PersonDto presenceCurrentPersonDto(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		var currentPersonDto = getCurrentPersonDto(req);
		if (currentPersonDto == null) {
			resp.sendRedirect(req.getContextPath() + "/api/V1/start");
			throw new IllegalStateException(NOT_FOUND_PERSON_SESSION_MESSAGE);
		}
		return currentPersonDto;
	}

	public static PersonDto getCurrentPersonDto(HttpServletRequest req) {
		var personDtoSession = req.getSession().getAttribute("currentPersonDto");
		if (personDtoSession instanceof PersonDto currentPersonDto) {
			return currentPersonDto;
		}
		return null;
	}
}
