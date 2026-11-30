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

        return UserDto.builder()
                .id(user.getId())
                .login(user.getAccount().getLogin())
                .role(user.getAccount().getRole())
                .fullName(user.getFullName())
                .personnelNumber(user.getPersonnelNumber())
                .dateOfBirth(user.getDateOfBirth())
                .isActive(user.getIsActive())
                .positionId(user.getPosition().getId())
                .positionTitle(user.getPosition().getTitle())
                .build();
    }
}