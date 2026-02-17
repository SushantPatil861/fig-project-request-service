package ai.growfig.project_request_service.service;

import ai.growfig.project_request_service.dto.ProductFilterRequest;
import ai.growfig.project_request_service.entity.Product;
import ai.growfig.project_request_service.repository.ProductRepository;
import ai.growfig.project_request_service.repository.specification.ProductSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> search(ProductFilterRequest request) {

        Specification<Product> spec = (root, query, cb) -> cb.conjunction();

        if (request.getCategory() != null)
            spec = spec.and(ProductSpecifications.hasCategory(request.getCategory()));

        if (request.getForm() != null)
            spec = spec.and(ProductSpecifications.hasProcess(request.getProcess()));

        if (request.getQ() != null)
            spec = spec.and(ProductSpecifications.textSearch(request.getQ()));

        return productRepository.findAll(spec);
    }

    public Optional<Product> getById(String id) {
        return productRepository.findById(UUID.fromString(id));
    }
}