package ai.growfig.project_request_service.repository;

import ai.growfig.project_request_service.entity.Certification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CertificationRepository extends JpaRepository<Certification, UUID> {
    Optional<Certification> findByName(String name);
}
