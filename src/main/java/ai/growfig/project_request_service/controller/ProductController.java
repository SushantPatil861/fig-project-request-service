package ai.growfig.project_request_service.controller;

import ai.growfig.project_request_service.dto.ProductFilterRequest;
import ai.growfig.project_request_service.entity.Product;
import ai.growfig.project_request_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam Map<String, Object> params
            ) {
        return ResponseEntity.ok(productService.search(new ObjectMapper().convertValue(params, ProductFilterRequest.class)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable String id) {
        return productService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
