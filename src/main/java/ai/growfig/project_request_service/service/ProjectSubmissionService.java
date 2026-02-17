package ai.growfig.project_request_service.service;

import ai.growfig.project_request_service.entity.Project;
import ai.growfig.project_request_service.exception.ProjectNotFoundException;
import ai.growfig.project_request_service.exception.ProjectSubmissionException;
import ai.growfig.project_request_service.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectSubmissionService {

    private final ProjectRepository projectRepository;

    public Project submit(UUID projectId) {

        Project project = projectRepository.findById(projectId).orElseThrow(ProjectNotFoundException::new);

        if (project.getProducts().isEmpty()) {
            throw new ProjectSubmissionException("Cannot submit empty project");
        }
        if (project.getStatus() == Project.ProjectStatus.SUBMITTED) {
            throw new ProjectSubmissionException("Project is already submitted");
        }
        project.setStatus(Project.ProjectStatus.SUBMITTED);
        return project;
    }
}
