package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.DivisionDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.DivisionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class DivisionService {

    private final DivisionRepository divisionRepository;

    public List<DivisionDto> getAllDivisions() {
        return divisionRepository.findAll().stream()
                .map(DivisionDto::fromEntity)
                .toList();
    }

}
