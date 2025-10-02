package com.todocode.academy.secure_blog_api.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;


public record AuthLoginRequestDTO(@NotBlank String username, @NotBlank String password) {
}
