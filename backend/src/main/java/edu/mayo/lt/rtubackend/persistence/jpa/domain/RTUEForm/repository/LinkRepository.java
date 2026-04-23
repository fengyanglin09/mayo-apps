package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Link;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LinkRepository extends JpaRepository<Link, Long> {
    Optional<Link> findByIdAndType(Long id, String type);
    List<Link> findByFormId(Long formId);
}
