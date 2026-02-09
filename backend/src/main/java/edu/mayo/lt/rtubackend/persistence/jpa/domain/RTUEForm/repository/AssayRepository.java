package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Assay;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssayRepository extends JpaRepository<Assay, Long> {
}
