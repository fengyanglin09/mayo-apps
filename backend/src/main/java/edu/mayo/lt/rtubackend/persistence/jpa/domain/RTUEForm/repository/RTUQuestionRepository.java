package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RTUQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RTUQuestionRepository extends JpaRepository<RTUQuestion, Long> {
}
