package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.ResponseLetter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResponseLetterRepository extends JpaRepository<ResponseLetter, Long> {
}
