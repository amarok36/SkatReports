package com.amarok36.SkatReports.dto;

import com.amarok36.SkatReports.entity.Account;
import com.amarok36.SkatReports.entity.Position;
import com.amarok36.SkatReports.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String login;
    private String role;
    private String fullName;
    private String personnelNumber;
    private LocalDate dateOfBirth;
    private Boolean isActive;
    private Long positionId;
    private String positionTitle;

    public static UserDto fromEntity(User user) {
        Account account = user.getAccount();
        Position position = user.getPosition();

        return UserDto.builder()
                .id(user.getId())
                .login(account.getLogin())
                .role(account.getRole())
                .fullName(user.getFullName())
                .personnelNumber(user.getPersonnelNumber())
                .dateOfBirth(user.getDateOfBirth())
                .isActive(user.getIsActive())
                .positionId(position.getId())
                .positionTitle(position.getTitle())
                .build();
    }
}