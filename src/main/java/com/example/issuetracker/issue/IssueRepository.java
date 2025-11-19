package com.example.issuetracker.issue;

import com.example.issuetracker.project.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findByProject(Project project);

    List<Issue> findByProjectAndStatus(Project project, Issue.Status status);
}
