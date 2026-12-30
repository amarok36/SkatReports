package com.amarok36.SkatReports.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record RegisterRequest(
        @NotBlank(message = "Логин обязателен")
        @Size(min = 3, max = 64, message = "Логин должен быть от 3 до 64 символов")
        String login,

        @NotBlank(message = "Пароль обязателен")
        @Size(min = 3, max = 128, message = "Пароль должен быть от 3 до 128 символов")
        String password,

        @NotBlank(message = "Повтор пароля обязателен")
        String retypePassword,

        @NotBlank(message = "Ф.И.О. обязательно")
        @Size(max = 256, message = "Ф.И.О. слишком длинное")
        String fullName,

        @NotNull(message = "Дата рождения обязательна")
        @Past(message = "Дата рождения не может быть сегодняшней или будущей")
        LocalDate dateOfBirth,

        @NotNull(message = "Должность обязательна")
        Long positionId,

        @NotBlank(message = "Табельный номер обязателен")
        @Pattern(regexp = "^(?=.*\\d).+$", message = "Табельный номер должен содержать хотя бы одну цифру")
        @Size(max = 32, message = "Табельный номер слишком длинный")
        String personnelNumber
) {}