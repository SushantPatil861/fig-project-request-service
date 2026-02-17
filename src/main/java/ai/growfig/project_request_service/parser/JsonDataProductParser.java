package ai.growfig.project_request_service.parser;

import ai.growfig.project_request_service.dto.RawProduct;
import ai.growfig.project_request_service.entity.Certification;
import ai.growfig.project_request_service.entity.Product;
import ai.growfig.project_request_service.entity.Supplier;
import ai.growfig.project_request_service.repository.CertificationRepository;
import ai.growfig.project_request_service.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class JsonDataProductParser implements ProductParser{

    private final SupplierRepository supplierRepository;
    private final CertificationRepository certificationRepository;

    @Override
    public Product parse(RawProduct raw) {

        Product product = new Product();

        product.setItemId(raw.getItemId());
        product.setCategory(raw.getCategory());
        product.setName(extractName(raw.getListing()));
        product.setSuggestedUse(raw.getSuggestedUse());

        if (raw.getDetails() != null) {
            product.setForm(raw.getDetails().get("form"));
            product.setProcess(raw.getDetails().get("process"));
        }

        parsePricing(raw.getPricing(), product);
        product.setSupplier(extractSupplier(raw.getListing()));
        product.setCertifications(parseCertifications(raw.getCertifications()));

        return product;
    }

    private String extractName(String listing) {
        return listing.split("—")[0].trim();
    }

    private Supplier extractSupplier(String listing) {
        String supplierName = listing.contains("—")
                ? listing.split("—")[1].trim()
                : "Unknown";

        return supplierRepository.findByName(supplierName)
                .orElseGet(() -> {
                    Supplier s = new Supplier();
                    s.setName(supplierName);
                    return supplierRepository.save(s);
                });
    }

    private void parsePricing(String pricing, Product product) {
        if (pricing == null) return;

        try {
            String[] parts = pricing.split(",");
            String pricePart = parts[0].replace("$", "").replace("/kg", "").trim();
            product.setPrice(Double.parseDouble(pricePart));

            if (parts.length > 1 && parts[1].toUpperCase().contains("MOQ")) {
                String moq = parts[1].replaceAll("[^0-9]", "");
                product.setMoq(Integer.parseInt(moq));
            }
        } catch (Exception ignored) {}
    }

    private Set<Certification> parseCertifications(String certString) {
        if (certString == null) return Set.of();

        String[] parts = certString.split("[|,;]");
        Set<Certification> result = new HashSet<>();

        for (String part : parts) {
            String name = part.trim();
            if (name.isEmpty()) continue;

            Certification cert = certificationRepository.findByName(name)
                    .orElseGet(() -> {
                        Certification c = new Certification();
                        c.setName(name);
                        return certificationRepository.save(c);
                    });

            result.add(cert);
        }

        return result;
    }
}
