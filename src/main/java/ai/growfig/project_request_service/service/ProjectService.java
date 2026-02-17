package ai.growfig.project_request_service.service;

import ai.growfig.project_request_service.dto.ProjectSubmitResponse;
import ai.growfig.project_request_service.entity.Product;
import ai.growfig.project_request_service.entity.Project;
import ai.growfig.project_request_service.entity.Requester;
import ai.growfig.project_request_service.entity.SampleRequest;
import ai.growfig.project_request_service.exception.ProductNotFoundException;
import ai.growfig.project_request_service.exception.ProjectNotFoundException;
import ai.growfig.project_request_service.exception.ProjectSubmissionException;
import ai.growfig.project_request_service.repository.ProductRepository;
import ai.growfig.project_request_service.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectService {

    private final ProjectSubmissionService projectSubmissionService;
    private final SampleRequestService sampleRequestService;
    private final ProjectRepository projectRepository;
    private final ProductRepository productRepository;

    public Project create(String name, String requesterId) {
        Project project = new Project();
        project.setName(name);
        project.setRequester(Requester.builder().id(UUID.fromString(requesterId)).build());
        return projectRepository.save(project);
    }

    public void addProduct(String projectId, String productId) {
        Project project = projectRepository.findById(UUID.fromString(projectId)).orElseThrow(ProjectNotFoundException::new);
        Product product = productRepository.findById(UUID.fromString(productId)).orElseThrow(ProductNotFoundException::new);
        project.getProducts().add(product);
    }

    public void removeProduct(String projectId, String productId) {
        Project project = projectRepository.findById(UUID.fromString(projectId))
                .orElseThrow(ProjectNotFoundException::new);
        if (project.getStatus() == Project.ProjectStatus.SUBMITTED) {
            throw new ProjectSubmissionException("Cannot modify submitted project");
        }
        project.getProducts().removeIf(p -> p.getId().equals(productId));
    }

    public ProjectSubmitResponse submit(String projectId) {
        Project project = projectSubmissionService.submit(UUID.fromString(projectId));
        List <SampleRequest> supplierRequests = project.getProducts().stream()
                .map(product -> sampleRequestService.makeRequest(product, project))
                .toList();
        return ProjectSubmitResponse.builder().submittedProject(project).supplierRequests(supplierRequests).build();
    }

    public Optional<Project> getById(UUID id) {
        return projectRepository.findById(id);
    }
}
