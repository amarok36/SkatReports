package com.amarok36.SkatReports.dto;

import java.time.LocalDate;

public record UserDto(
        Long id,
        String login,
        String role,
        String fullName,
        String personnelNumber,
        LocalDate dateOfBirth,
        Boolean isActive,
        Long positionId,
        String positionTitle
) {}