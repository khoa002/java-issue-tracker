package com.example.issuetracker.project.dto;

import com.example.issuetracker.project.Project;

import java.time.Instant;

public record ProjectSummaryDto(
        Long id,
        String name,
        String description,
        Instant createdAt
) {
    public static ProjectSummaryDto from(Project project) {
        return new ProjectSummaryDto(project.getId(), project.getName(), project.getDescription(), project.getCreatedAt());
    }
}
