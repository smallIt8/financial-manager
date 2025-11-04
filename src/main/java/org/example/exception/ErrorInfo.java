package org.example.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorInfo {
	private String message;
	private Integer errorCode;
	private String exception;
	private Map<String, List<String>> errors;
}
