package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Form;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.FormMerge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FormMergeRepository extends JpaRepository<FormMerge, Long> {


    long deleteByForm(Form form);

    List<FormMerge> findByForm_Id(Long id);
}
