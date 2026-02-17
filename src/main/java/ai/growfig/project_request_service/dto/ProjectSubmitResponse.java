package ai.growfig.project_request_service.dto;

import ai.growfig.project_request_service.entity.Project;
import ai.growfig.project_request_service.entity.SampleRequest;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProjectSubmitResponse {
    private Project submittedProject;
    private List<SampleRequest> supplierRequests;
}
