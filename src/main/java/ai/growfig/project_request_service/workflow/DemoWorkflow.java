package ai.growfig.project_request_service.workflow;

import java.util.LinkedHashMap;
import java.util.Map;

public interface DemoWorkflow {

    Object seed();
    Object search(String query);
    Object createProject();
    Object submit();

    default Map<String, Object> run(String query) {

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("seedResult", seed());
        result.put("searchResults", search(query));
        result.put("projectCreationResult", createProject());
        result.put("submissionResult", submit());

        return result;
    }

}

