package ai.growfig.project_request_service.repository.specification;

import ai.growfig.project_request_service.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecifications {

    public static Specification<Product> hasCategory(String category) {
        return (root, query, cb) ->
                cb.equal(cb.lower(root.get("category")), category.toLowerCase());
    }

    public static Specification<Product> hasProcess(String process) {
        return (root, query, cb) ->
                cb.equal(cb.lower(root.get("process")), process.toLowerCase());
    }

    public static Specification<Product> hasForm(String form) {
        return (root, query, cb) ->
                cb.equal(cb.lower(root.get("form")), form.toLowerCase());
    }

    public static Specification<Product> textSearch(String q) {
        return (root, query, cb) -> {
            String pattern = "%" + q.toLowerCase() + "%";
            return cb.like(cb.lower(root.get("name")), pattern);
        };
    }
}
