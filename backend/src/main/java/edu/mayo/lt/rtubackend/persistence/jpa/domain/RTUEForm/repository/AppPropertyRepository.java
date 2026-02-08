package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.AppProperty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppPropertyRepository extends JpaRepository<AppProperty, Long> {
    Optional<AppProperty> findByNameIgnoreCase(String name);
}
