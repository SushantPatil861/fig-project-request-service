package ai.growfig.project_request_service.repository;

import ai.growfig.project_request_service.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, UUID> {
}
