package ai.growfig.project_request_service.repository;

import ai.growfig.project_request_service.entity.Requester;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RequesterRepository extends JpaRepository<Requester, UUID> {
}
