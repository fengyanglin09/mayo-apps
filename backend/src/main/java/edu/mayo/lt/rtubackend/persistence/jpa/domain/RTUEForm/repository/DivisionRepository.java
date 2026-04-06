package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Division;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Site;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DivisionRepository extends JpaRepository<Division, Long> {

    List<Division> findByActiveFalse();

    List<Division> findByActiveTrue();

    Optional<Division> findByNameIgnoreCase(String name);

    @Query("select d from Division d where d.site = ?1")
    List<Division> findBySite(Site site);

    List<Division> findBySite_Id(Long id);

    List<Division> findByActive(Boolean active);

    List<Division> findByActiveTrueAndSite_Id(Long id);
}
