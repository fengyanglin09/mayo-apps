package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Platform;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlatformRepository extends JpaRepository<Platform, Long> {
}
