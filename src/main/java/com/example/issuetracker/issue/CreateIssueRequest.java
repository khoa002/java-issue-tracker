package com.example.issuetracker.issue;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateIssueRequest {
    @NotBlank
    @Size(max = 255)
    private String title;

    @Size(max = 4000)
    private String description;

    // default priority MEDIUM
    private Issue.Priority priority = Issue.Priority.MEDIUM;

}
