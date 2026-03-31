package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.GeneratedResponseLetter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GeneratedResponseLetterRepository extends JpaRepository<GeneratedResponseLetter, Long> {
    List<GeneratedResponseLetter> findByFormId(Long formId);
}