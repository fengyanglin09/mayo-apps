package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.InstrumentClassificationDefDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.InstrumentClassificationDefRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class InstrumentClassificationDefService {

    private final InstrumentClassificationDefRepository instrumentClassificationDefRepository;

    public List<InstrumentClassificationDefDto> getAllInstrumentClassificationDefs() {
        return instrumentClassificationDefRepository.findAll().stream()
                .map(InstrumentClassificationDefDto::fromEntity)
                .toList();
    }

}
