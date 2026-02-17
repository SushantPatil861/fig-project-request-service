package ai.growfig.project_request_service.service;

import ai.growfig.project_request_service.entity.Product;
import ai.growfig.project_request_service.entity.Project;
import ai.growfig.project_request_service.entity.SampleRequest;
import ai.growfig.project_request_service.repository.SampleRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class SampleRequestService {

    private final SampleRequestRepository sampleRequestRepository;

    public SampleRequest makeRequest(Product product, Project project) {
        return sampleRequestRepository.save(SampleRequest.builder()
                        .requester(project.getRequester())
                        .product(product).build());
    }
}
