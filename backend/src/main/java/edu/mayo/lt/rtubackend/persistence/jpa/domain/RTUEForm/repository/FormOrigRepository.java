package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.FormOrig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FormOrigRepository extends JpaRepository<FormOrig, Long> {
    boolean existsByTrackingNumberIgnoreCase( String trackingNumber);

    Optional<FormOrig> findByTrackingNumberIgnoreCase(String trackingNumber);
}
