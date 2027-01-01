package com.amarok36.SkatReports.dto;

public record ReportTemplateDto(
        Long id,
        String title,
        String description,
        Boolean isActive,
        Long createdBy,
        String createdByName
) {}