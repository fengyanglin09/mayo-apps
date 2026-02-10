package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Laboratory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LaboratoryRepository extends JpaRepository<Laboratory, Long> {
    Optional<Laboratory> findByName(String name);


    List<Laboratory> findByActiveFalse();

    List<Laboratory> findByActiveTrue();
}
