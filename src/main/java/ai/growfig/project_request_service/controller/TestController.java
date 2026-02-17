package ai.growfig.project_request_service.controller;

import ai.growfig.project_request_service.workflow.DefaultDemoWorkflow;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {

    private final DefaultDemoWorkflow demoWorkflow;

    @PostMapping("/demo")
    public Map<String, Object> demo(@PathVariable(value = "q", required = false) String query) {
        return demoWorkflow.run(query);
    }
}
