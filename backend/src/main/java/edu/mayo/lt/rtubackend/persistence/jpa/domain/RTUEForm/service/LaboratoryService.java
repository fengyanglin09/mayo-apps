package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.LaboratoryDto;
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

}
