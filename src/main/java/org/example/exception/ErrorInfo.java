package org.example.exception;

import lombok.Builder;

@Builder
public class ErrorInfo {
	private String message;
	private Integer errorCode;
	private String exception;
}
