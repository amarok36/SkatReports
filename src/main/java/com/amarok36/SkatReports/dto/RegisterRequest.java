package com.amarok36.SkatReports.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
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
    @PastOrPresent(message = "Дата рождения не может быть в будущем")
    private LocalDate dateOfBirth;

    @NotNull(message = "Должность обязательна")
    private Long positionId;

    @NotBlank(message = "Табельный номер обязателен")
    @Size(max = 32, message = "Табельный номер слишком длинный")
    private String personnelNumber;
}