package ai.growfig.project_request_service.service;

import ai.growfig.project_request_service.dto.RawProduct;
import ai.growfig.project_request_service.entity.Product;
import ai.growfig.project_request_service.parser.ProductParser;
import ai.growfig.project_request_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductIngestionService {

    private final ProductParser productParser;
    private final ProductRepository productRepository;

    @Transactional
    public int ingestFromFile(String path) {

        try {
            ClassPathResource resource = new ClassPathResource(path);

            List<RawProduct> rawProducts = new ObjectMapper().readValue(
                    resource.getInputStream(),
                    new TypeReference<>() {}
            );

            List<Product> products = rawProducts.stream()
                    .map(productParser::parse)
                    .toList();

            productRepository.saveAll(products);

            return products.size();

        } catch (Exception e) {
            throw new RuntimeException("Failed to ingest products", e);
        }
    }
}
