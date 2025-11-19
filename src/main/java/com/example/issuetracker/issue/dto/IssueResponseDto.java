package com.example.issuetracker.issue.dto;

import com.example.issuetracker.issue.Issue;
import com.example.issuetracker.project.dto.ProjectSummaryDto;

import java.time.Instant;

public record IssueResponseDto(
        Long id,
        ProjectSummaryDto project,
        String title,
        String description,
        Issue.Status status,
        Issue.Priority priority,
        Instant createdAt,
        Instant updatedAt
) {
    public static IssueResponseDto from(Issue issue) {
        return new IssueResponseDto(
                issue.getId(),
                ProjectSummaryDto.from(issue.getProject()),
                issue.getTitle(),
                issue.getDescription(),
                issue.getStatus(),
                issue.getPriority(),
                issue.getCreatedAt(),
                issue.getUpdatedAt()
        );
    }
}
