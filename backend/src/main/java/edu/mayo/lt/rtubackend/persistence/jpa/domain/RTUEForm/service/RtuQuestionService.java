package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RTUQuestionDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.RTUQuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RtuQuestionService {

    private final RTUQuestionRepository rtuQuestionRepository;

    public List<RTUQuestionDto> findAllRTUQuestions() {

            return rtuQuestionRepository.findAll().stream()
                            .map(RTUQuestionDto::fromEntity)
                            .toList();

    }

}
