package com.example.issuetracker.project;

import com.example.issuetracker.project.dto.ProjectSummaryDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectRepository projectRepository;

    public ProjectController(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectSummaryDto createProject(@Valid @RequestBody CreateProjectRequest request) {
        Project project = new Project();
        project.setName(request.getName());
        project.setDescription(request.getDescription());

        Project saved = projectRepository.save(project);
        return ProjectSummaryDto.from(saved);
    }

    @GetMapping
    public List<ProjectSummaryDto> listProjects() {
        return projectRepository.findAll()
                .stream()
                .map(ProjectSummaryDto::from)
                .toList();
    }

    @GetMapping("/{id}")
    public ProjectSummaryDto getProject(@PathVariable Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        return ProjectSummaryDto.from(project);
    }
}
