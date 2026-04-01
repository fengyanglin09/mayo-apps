package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.GeneratedResponseLetterDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Form;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.GeneratedResponseLetter;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.ResponseLetter;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.GeneratedResponseLetterRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.ResponseLetterRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GeneratedResponseLetterService {

    private final GeneratedResponseLetterRepository generatedResponseLetterRepository;
    private final FormRepository formRepository;
    private final ResponseLetterRepository responseLetterRepository;

    @Transactional(readOnly = true)
    public List<GeneratedResponseLetterDto> getAllGeneratedResponseLetters() {
        return generatedResponseLetterRepository.findAll().stream()
                .map(GeneratedResponseLetterDto::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public GeneratedResponseLetterDto getGeneratedResponseLetterById(Long id) {
        return GeneratedResponseLetterDto.fromEntity(
                generatedResponseLetterRepository.findById(id).orElse(null)
        );
    }

    @Transactional(readOnly = true)
    public List<GeneratedResponseLetterDto> getGeneratedResponseLettersByFormId(Long formId) {
        return generatedResponseLetterRepository.findByFormId(formId).stream()
                .map(GeneratedResponseLetterDto::fromEntity)
                .toList();
    }

    @Transactional
    public GeneratedResponseLetterDto createGeneratedResponseLetter(GeneratedResponseLetterDto dto, UserEntity user) {
        GeneratedResponseLetter entity = dto.toEntity();
        entity.setForm(resolveForm(dto.getFormId()));
        entity.setResponseLetter(resolveResponseLetter(dto.getResponseLetterId()));
        entity.setUpdtTime(Instant.now());
        entity.setUpdtUser(user.getLanId());
        GeneratedResponseLetter savedEntity = generatedResponseLetterRepository.save(entity);
        return GeneratedResponseLetterDto.fromEntity(savedEntity);
    }

    @Transactional
    public GeneratedResponseLetterDto updateGeneratedResponseLetter(Long id, GeneratedResponseLetterDto dto, UserEntity user) {
        GeneratedResponseLetter entity = generatedResponseLetterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("GeneratedResponseLetter not found"));

        entity.setForm(resolveForm(dto.getFormId()));
        entity.setResponseLetter(resolveResponseLetter(dto.getResponseLetterId()));
        entity.setLetterText(dto.getLetterText());
        entity.setUpdtTime(Instant.now());
        entity.setUpdtUser(user.getLanId());

        GeneratedResponseLetter savedEntity = generatedResponseLetterRepository.save(entity);
        return GeneratedResponseLetterDto.fromEntity(savedEntity);
    }

    @Transactional
    public void deleteGeneratedResponseLetter(Long id) {
        generatedResponseLetterRepository.deleteById(id);
    }

    private Form resolveForm(Long formId) {
        if (formId == null) {
            return null;
        }

        return formRepository.findById(formId)
                .orElseThrow(() -> new RuntimeException("Form not found"));
    }

    private ResponseLetter resolveResponseLetter(Long responseLetterId) {
        if (responseLetterId == null) {
            return null;
        }

        return responseLetterRepository.findById(responseLetterId)
                .orElseThrow(() -> new RuntimeException("ResponseLetter not found"));
    }
}