package ai.growfig.project_request_service.parser;

import ai.growfig.project_request_service.dto.RawProduct;
import ai.growfig.project_request_service.entity.Product;

public interface ProductParser {
    Product parse(RawProduct raw);
}