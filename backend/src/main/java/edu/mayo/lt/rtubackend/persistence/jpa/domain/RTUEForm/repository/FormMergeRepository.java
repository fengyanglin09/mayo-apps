package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.FormMerge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FormMergeRepository extends JpaRepository<FormMerge, Long> {
    List<FormMerge> findByFormid_Id(Long id);
}
