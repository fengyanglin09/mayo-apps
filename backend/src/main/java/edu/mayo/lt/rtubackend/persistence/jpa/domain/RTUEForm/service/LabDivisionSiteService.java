package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.DivisionDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.LaboratoryDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.DivisionRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.LaboratoryRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.SiteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class LabDivisionSiteService {

    private final SiteRepository siteRepository;

    private final LaboratoryRepository laboratoryRepository;

    private final DivisionRepository divisionRepository;


    public List<LaboratoryDto> getLaboratories(Boolean active) {

        if (active) {
            return laboratoryRepository.findByActiveTrue()
                    .stream().map(LaboratoryDto::fromEntity).toList();
        }

        return laboratoryRepository.findByActiveFalse()
                .stream().map(LaboratoryDto::fromEntity).toList();

    }


    public List<DivisionDto> getDivisions(Boolean active) {
        if (active) {
            return divisionRepository.findByActiveTrue()
                    .stream().map(DivisionDto::fromEntity).toList();
        }

        return divisionRepository.findByActiveFalse()
                .stream().map(DivisionDto::fromEntity).toList();
    }


}
