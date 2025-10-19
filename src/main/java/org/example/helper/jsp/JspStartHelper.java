package org.example.helper.jsp;

import lombok.experimental.UtilityClass;

@UtilityClass
public class JspStartHelper {

	private final String PATTERN_PATH = "WEB-INF/jsp/menu/start/%s.jsp";

	public static String getPath(String jspName) {
		return String.format(PATTERN_PATH, jspName);
	}
}
