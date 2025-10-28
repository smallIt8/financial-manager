package org.example.model.dto;

import lombok.Builder;

@Builder
public record PersonLoginDto(String userName, String password) {
}
