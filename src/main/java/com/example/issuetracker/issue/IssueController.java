package com.example.issuetracker.issue;

import com.example.issuetracker.issue.dto.IssueResponseDto;
import com.example.issuetracker.project.Project;
import com.example.issuetracker.project.ProjectRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class IssueController {

    private final IssueRepository issueRepository;
    private final ProjectRepository projectRepository;

    public IssueController(IssueRepository issueRepository,
                           ProjectRepository projectRepository) {
        this.issueRepository = issueRepository;
        this.projectRepository = projectRepository;
    }

    @PostMapping("/api/projects/{projectId}/issues")
    @ResponseStatus(HttpStatus.CREATED)
    public IssueResponseDto createIssue(@PathVariable Long projectId,
                                        @Valid @RequestBody CreateIssueRequest request) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Issue issue = new Issue();
        issue.setProject(project);
        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        issue.setPriority(request.getPriority());

        Issue saved = issueRepository.save(issue);
        return IssueResponseDto.from(saved);
    }

    @GetMapping("/api/projects/{projectId}/issues")
    public List<IssueResponseDto> listIssues(@PathVariable Long projectId,
                                             @RequestParam(required = false) Issue.Status status) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        List<Issue> issues = (status != null)
                ? issueRepository.findByProjectAndStatus(project, status)
                : issueRepository.findByProject(project);

        return issues.stream()
                .map(IssueResponseDto::from)
                .toList();
    }

    @PatchMapping("/api/issues/{id}")
    public IssueResponseDto updateIssueStatus(@PathVariable Long id,
                                              @RequestParam Issue.Status status) {

        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        issue.setStatus(status);
        Issue saved = issueRepository.save(issue);

        return IssueResponseDto.from(saved);
    }
}
