package ai.growfig.project_request_service.workflow;

import ai.growfig.project_request_service.dto.ProductFilterRequest;
import ai.growfig.project_request_service.entity.Product;
import ai.growfig.project_request_service.entity.Project;
import ai.growfig.project_request_service.entity.Requester;
import ai.growfig.project_request_service.repository.RequesterRepository;
import ai.growfig.project_request_service.service.ProductIngestionService;
import ai.growfig.project_request_service.service.ProductService;
import ai.growfig.project_request_service.service.ProjectService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class DefaultDemoWorkflow implements DemoWorkflow {

    private final ProductService productService;
    private final ProjectService projectService;
    private final ProductIngestionService productIngestionService;
    private final RequesterRepository requesterRepository;

    private Project project;
    private final List<Product> products = new ArrayList<>();
    private Requester requester;

    @PostConstruct
    public void init() {
        requester = requesterRepository.save(Requester.builder().name("dummyName").email("dummy@email.com").build());
    }

    @Override
    public Object seed() {
        int count = productIngestionService.ingestFromFile("data/products.json");
        return Map.of("productsSeeded", count);
    }

    @Override
    public Object search(String query) {
        return productService.search(ProductFilterRequest.builder().q(query).build()).stream()
                .peek(products::add)
                .map(Product::getName)
                .toList();
    }

    @Override
    public Object createProject() {
        project = projectService.create("New Project Launch", requester.getId().toString());
        products.forEach(product -> projectService.addProduct(project.getId().toString(), product.getId().toString()));
        return Map.of("projectId", project.getId(), "status", project.getStatus());
    }

    @Override
    public Object submit() {
        return projectService.submit(project.getId().toString());
    }
}
