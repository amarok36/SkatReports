package com.amarok36.SkatReports.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Логин обязателен")
    @Size(min = 3, max = 64, message = "Логин должен быть от 3 до 64 символов")
    private String login;

    @NotBlank(message = "Пароль обязателен")
    @Size(min = 3, max = 128, message = "Пароль должен быть от 3 до 128 символов")
    private String password;

    @NotBlank(message = "Повтор пароля обязателен")
    private String retypePassword;

    @NotBlank(message = "Ф.И.О. обязательно")
    @Size(max = 256, message = "Ф.И.О. слишком длинное")
    private String fullName;

    @NotNull(message = "Дата рождения обязательна")
    @Past(message = "Дата рождения не может быть сегодняшней или будущей")
    private LocalDate dateOfBirth;

    @NotNull(message = "Должность обязательна")
    private Long positionId;

    @NotBlank(message = "Табельный номер обязателен")
    @Pattern(regexp = "^(?=.*\\d).+$", message = "Табельный номер должен содержать хотя бы одну цифру")
    @Size(max = 32, message = "Табельный номер слишком длинный")
    private String personnelNumber;
}