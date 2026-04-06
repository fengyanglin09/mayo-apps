package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.exception.NotFoundException;
import edu.mayo.lt.rtubackend.exception.ValidationException;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.FormDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Form;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class FormService {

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


    @Transactional(readOnly = true)
    public Form resolveUniqueFormByTrackingNumber(String trackingNumber) {
        List<Form> matches = formRepository.findAllByTrackingNumberIgnoreCase(trackingNumber);
        if (matches == null || matches.isEmpty()) {
            throw new NotFoundException("Form not found with tracking number: " + trackingNumber);
        }
        if (matches.size() > 1) {
            throw new ValidationException("Multiple forms found with tracking number: " + trackingNumber + ". Please contact administrator.");
        }
        return matches.get(0);
    }

}
