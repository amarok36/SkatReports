package com.amarok36.SkatReports.rest;

import com.amarok36.SkatReports.dto.PositionDto;
import com.amarok36.SkatReports.entity.Position;
import com.amarok36.SkatReports.repository.PositionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/positions")
public class PositionController {

    private final PositionRepository positionRepository;

    public PositionController(PositionRepository positionRepository) {
        this.positionRepository = positionRepository;
    }

    @GetMapping
    public ResponseEntity<List<PositionDto>> getAll() {
        List<PositionDto> positions = positionRepository.findAll().stream()
                .map(this::toDto)
                .toList();

        return ResponseEntity.ok(positions);
    }

    private PositionDto toDto(Position p) {
        return new PositionDto(p.getId(), p.getTitle());
    }
}
