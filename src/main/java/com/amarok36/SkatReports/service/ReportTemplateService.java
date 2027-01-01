package com.amarok36.SkatReports.service;

import com.amarok36.SkatReports.dto.ReportTemplateDto;
import com.amarok36.SkatReports.entity.ReportTemplate;
import com.amarok36.SkatReports.exception.ReportTemplateNotFoundException;
import com.amarok36.SkatReports.repository.ReportTemplateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReportTemplateService {

    private final ReportTemplateRepository reportTemplateRepository;

    public ReportTemplateService(ReportTemplateRepository reportTemplateRepository) {
        this.reportTemplateRepository = reportTemplateRepository;
    }

    public ReportTemplateDto getById(Long id) {
        ReportTemplate template = reportTemplateRepository.findById(id)
                .orElseThrow(() -> new ReportTemplateNotFoundException("Тип отчёта с id=" + id + " не найден"));
        return toDto(template);
    }

    public List<ReportTemplateDto> getAll() {
        return reportTemplateRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    private ReportTemplateDto toDto(ReportTemplate template) {
        return new ReportTemplateDto(
                template.getId(),
                template.getTitle(),
                template.getDescription(),
                template.getIsActive(),
                template.getCreatedBy().getId(),
                template.getCreatedBy().getFullName()
        );
    }
}