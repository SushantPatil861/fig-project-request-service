package ai.growfig.project_request_service.repository;

import ai.growfig.project_request_service.entity.SampleRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SampleRequestRepository extends JpaRepository<SampleRequest, UUID> {
}
