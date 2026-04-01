package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.FormDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class formService {

    private final FormRepository formRepository;

    public FormDto getFormByIdAndType(Long id, String type) {
        return formRepository.findByIdAndType(id, type)
                .map(FormDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Form not found with id: " + id + " and type: " + type));
    }

    public FormDto getFormByTrackNumber(String trackNumber) {
        return this.formRepository.findByTrackingNumberIgnoreCase(trackNumber)
                .map(FormDto::fromEntity)
                .orElseThrow(() -> new RuntimeException("Form not found with track number: " + trackNumber));
    }

}
