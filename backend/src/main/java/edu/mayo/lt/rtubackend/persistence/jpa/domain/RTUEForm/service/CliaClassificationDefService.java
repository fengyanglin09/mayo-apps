package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.CliaClassificationDefDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.CliaClassificationDefRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CliaClassificationDefService {

    private final CliaClassificationDefRepository cliaClassificationDefRepository;

    public List<CliaClassificationDefDto> getAllCliaClassificationDefs() {
        return cliaClassificationDefRepository.findAll().stream()
                .map(CliaClassificationDefDto::fromEntity)
                .toList();
    }

}
