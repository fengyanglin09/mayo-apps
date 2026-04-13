package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Form;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FormRepository extends JpaRepository<Form, Long> {
    Optional<Form> findByIdAndType(Long id, String type);

    @EntityGraph(attributePaths = {"status", "status.phases", "disposition"})
    Optional<Form> findByTrackingNumberIgnoreCase(String trackingNumber);

    // return all forms matching the tracking number (case-insensitive).
    // Use this when the DB may contain duplicates and the caller wants to detect/handle them.
    @EntityGraph(attributePaths = {"status", "status.phases", "disposition"})
    List<Form> findAllByTrackingNumberIgnoreCase(String trackingNumber);

}
