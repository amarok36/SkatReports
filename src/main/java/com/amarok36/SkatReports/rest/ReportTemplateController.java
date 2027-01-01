package com.amarok36.SkatReports.rest;

import com.amarok36.SkatReports.dto.ReportTemplateDto;
import com.amarok36.SkatReports.service.ReportTemplateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/report-templates")
public class ReportTemplateController {

    private final ReportTemplateService reportTemplateService;

    public ReportTemplateController(ReportTemplateService reportTemplateService) {
        this.reportTemplateService = reportTemplateService;
    }

    @GetMapping
    public ResponseEntity<List<ReportTemplateDto>> getAll() {
        return ResponseEntity.ok(reportTemplateService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReportTemplateDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reportTemplateService.getById(id));
    }
}