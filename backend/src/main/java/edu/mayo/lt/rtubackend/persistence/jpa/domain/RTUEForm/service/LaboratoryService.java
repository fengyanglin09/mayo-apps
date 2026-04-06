package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.LaboratoryDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Division;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.LaboratoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class LaboratoryService {

    private final LaboratoryRepository laboratoryRepository;

    public List<LaboratoryDto> findAll() {
        return laboratoryRepository.findAll().stream()
                .map(LaboratoryDto::fromEntity)
                .toList();
    }

    public List<LaboratoryDto> getLaboratoriesByActive(Boolean active) {

        return laboratoryRepository.findByDivision_Active(active).stream().map(LaboratoryDto::fromEntity).toList();


    }

    public List<LaboratoryDto> getAllActiveLabsByDivisionId(Long divisionId) {
        return laboratoryRepository.findByDivision_ActiveTrueAndDivision_Id(divisionId).stream()
                .map(LaboratoryDto::fromEntity)
                .toList();
    }

}
