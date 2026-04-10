package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.PersonOrig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonOrigRepository extends JpaRepository<PersonOrig, Long> {
	List<PersonOrig> findByFormOrigId(Long formOrigId);
}
