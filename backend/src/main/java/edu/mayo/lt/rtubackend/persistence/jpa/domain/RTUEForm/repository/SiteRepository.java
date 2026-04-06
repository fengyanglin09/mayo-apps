package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Site;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SiteRepository extends JpaRepository<Site, Long> {
    Optional<Site> findByName(String name);

    List<Site> findByActive(Boolean active);
}
