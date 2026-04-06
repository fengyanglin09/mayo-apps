package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.PhaseDef;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PhaseDefRepository extends JpaRepository<PhaseDef, Long> {
    Optional<PhaseDef> findByPhase(String phase);

    Optional<PhaseDef> findByPhaseIgnoreCase(String phase);

    List<PhaseDef> findByActiveTrue();
}
