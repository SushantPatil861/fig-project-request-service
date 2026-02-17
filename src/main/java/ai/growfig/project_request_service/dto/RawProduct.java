package ai.growfig.project_request_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class RawProduct {

    @JsonProperty("item_id")
    private String itemId;
    private String listing;
    private String category;
    private Map<String, String> details;
    private String certifications;
    private String pricing;

    @JsonProperty("suggested_use")
    private String suggestedUse;
    private String notes;
    private String sourcing;
    private String availability;
    private String technical;
}