package com.amarok36.SkatReports.dto;

import com.amarok36.SkatReports.entity.Position;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PositionDto {

    private Long id;
    private String title;

    public static PositionDto fromEntity(Position position) {
        return PositionDto.builder()
                .id(position.getId())
                .title(position.getTitle())
                .build();
    }
}