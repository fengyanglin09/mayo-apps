package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;


import edu.mayo.lt.rtubackend.common.model.PageRequest;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.repository.ResponseLetterJOOQRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.ResponseLetterDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.ResponseLetter;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.ResponseLetterRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResponseLetterService {

    private final ResponseLetterRepository responseLetterRepository;
    private final ResponseLetterJOOQRepository responseLetterJOOQRepository;


    @Transactional(readOnly = true)
    public List<ResponseLetterDto> getAllResponseLetters() {
        return responseLetterRepository.findAll().stream()
                .map(ResponseLetterDto::fromEntity)
                .toList();
    }


    @Transactional(readOnly = true)
    public ResponseLetterDto getResponseLetterById(Long id) {
        return ResponseLetterDto.fromEntity(responseLetterRepository.findById(id).orElse(null));
    }

    @Transactional
    public ResponseLetterDto createResponseLetter(ResponseLetterDto dto, UserEntity user) {
        ResponseLetter entity = dto.toEntity();
        entity.setUpdtTime(Instant.now());
        entity.setUpdtUser(user.getLanId());
        ResponseLetter savedEntity = responseLetterRepository.save(entity);
        return ResponseLetterDto.fromEntity(savedEntity);
    }


    @Transactional
    public ResponseLetterDto updateResponseLetter(Long id, ResponseLetterDto dto, UserEntity user) {
        ResponseLetter entity = responseLetterRepository.findById(id).orElseThrow(() -> new RuntimeException("ResponseLetter not found"));
        entity.setName(dto.getName());
        entity.setTemplate(dto.getTemplate());
        entity.setTemplateTxt(dto.getTemplateTxt());
        entity.setUpdtTime(Instant.now());
        entity.setUpdtUser(user.getLanId());
        ResponseLetter savedEntity = responseLetterRepository.save(entity);
        return ResponseLetterDto.fromEntity(savedEntity);
    }


    @Transactional
    public ResponseLetterDto activateResponseLetter(Long id, UserEntity user) {
        ResponseLetter entity = responseLetterRepository.findById(id).orElseThrow(() -> new RuntimeException("ResponseLetter not found"));
        entity.setActive(true);
        entity.setUpdtTime(Instant.now());
        entity.setUpdtUser(user.getLanId());
        ResponseLetter savedEntity = responseLetterRepository.save(entity);
        return ResponseLetterDto.fromEntity(savedEntity);
    }


    @Transactional
    public ResponseLetterDto deactivateResponseLetter(Long id, UserEntity user) {
        ResponseLetter entity = responseLetterRepository.findById(id).orElseThrow(() -> new RuntimeException("ResponseLetter not found"));
        entity.setActive(false);
        entity.setUpdtTime(Instant.now());
        entity.setUpdtUser(user.getLanId());
        ResponseLetter savedEntity = responseLetterRepository.save(entity);
        return ResponseLetterDto.fromEntity(savedEntity);
    }

    @Transactional(readOnly = true)
    public PageResponse<ResponseLetterJOOQRepository.ResponseLetterRow> getPaginatedResponseLetters(
            int page,
            int size,
            List<PageRequest.Sort> sorts,
            List<PageRequest.Filter> filters
            ) {
        return responseLetterJOOQRepository.getResponseLetters(page, size, sorts, filters);
    }

}
