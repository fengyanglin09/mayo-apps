package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RequestOrig;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestOrigRepository extends JpaRepository<RequestOrig, Long> {
}
