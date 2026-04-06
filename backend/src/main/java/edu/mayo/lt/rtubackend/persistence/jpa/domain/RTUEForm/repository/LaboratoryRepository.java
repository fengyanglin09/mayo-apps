package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Laboratory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LaboratoryRepository extends JpaRepository<Laboratory, Long> {
    Optional<Laboratory> findByName(String name);


    List<Laboratory> findByActiveFalse();

    List<Laboratory> findByActiveTrue();

    List<Laboratory> findByDivision_Id(Long id);

    List<Laboratory> findByDivision_Active(Boolean active);

    List<Laboratory> findByDivision_ActiveTrueAndDivision_Id(Long id);
}
