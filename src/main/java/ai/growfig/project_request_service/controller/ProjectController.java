package ai.growfig.project_request_service.controller;

import ai.growfig.project_request_service.dto.CreateProjectRequest;
import ai.growfig.project_request_service.entity.Project;
import ai.growfig.project_request_service.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<Project> createProject(
            @RequestBody CreateProjectRequest request
    ) {
        Project project = projectService.create(
                request.getName(),
                request.getRequesterId()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(project);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProject(@PathVariable UUID id) {

        return projectService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{projectId}/products/{productId}")
    public ResponseEntity<Void> addProduct(
            @PathVariable String projectId,
            @PathVariable String productId
    ) {
        projectService.addProduct(projectId, productId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{projectId}/products/{productId}")
    public ResponseEntity<Project> removeProduct(
            @PathVariable String projectId,
            @PathVariable String productId
    ) {
        projectService.removeProduct(projectId, productId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{projectId}/submit")
    public ResponseEntity<Map<String, Object>> submitProject(
            @PathVariable String projectId
    ) {
        projectService.submit(projectId);
        return ResponseEntity.ok().build();
    }
}
