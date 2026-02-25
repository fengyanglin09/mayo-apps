package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RequestDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.RequestRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class RequestService {

    private final RequestRepository requestRepository;

    public RequestDto getRequestById(Long id) {
        return this.requestRepository.findById(id)
                .map(RequestDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));
    }

}
