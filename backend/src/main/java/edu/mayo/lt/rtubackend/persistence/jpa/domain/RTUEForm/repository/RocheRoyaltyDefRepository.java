package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RocheRoyaltyDef;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RocheRoyaltyDefRepository extends JpaRepository<RocheRoyaltyDef, Long> {
    List<RocheRoyaltyDef> findAllByActive(Boolean active);
}
