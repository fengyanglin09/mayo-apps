package edu.mayo.lt.rtubackend.api.controller;

import edu.mayo.lt.rtubackend.common.model.PageRequest;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.repository.ResponseLetterJOOQRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.ResponseLetterDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.ResponseLetterService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/response-letters")
@RequiredArgsConstructor
public class ResponseLetterController {
    private final ResponseLetterService responseLetterService;

    @GetMapping
    public ResponseEntity<List<ResponseLetterDto>> getAllResponseLetters() {
        return ResponseEntity.ok(responseLetterService.getAllResponseLetters());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseLetterDto> getResponseLetterById(@PathVariable Long id) {
        ResponseLetterDto dto = responseLetterService.getResponseLetterById(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ResponseLetterDto> createResponseLetter(@RequestBody ResponseLetterDto dto, UserEntity user) {
        ResponseLetterDto created = responseLetterService.createResponseLetter(dto, user);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseLetterDto> updateResponseLetter(
            @PathVariable Long id,
            @RequestBody ResponseLetterDto dto,
            UserEntity user) {
        ResponseLetterDto updated = responseLetterService.updateResponseLetter(id, dto, user);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/activate")
    public ResponseEntity<ResponseLetterDto> activateResponseLetter(@PathVariable Long id, UserEntity user) {
        ResponseLetterDto activated = responseLetterService.activateResponseLetter(id, user);
        return ResponseEntity.ok(activated);
    }

    @PostMapping("/{id}/deactivate")
    public ResponseEntity<ResponseLetterDto> deactivateResponseLetter(@PathVariable Long id, UserEntity user) {
        ResponseLetterDto deactivated = responseLetterService.deactivateResponseLetter(id, user);
        return ResponseEntity.ok(deactivated);
    }

    @PostMapping("/page")
    public ResponseEntity<PageResponse<ResponseLetterJOOQRepository.ResponseLetterRow>> getPaginatedResponseLetters(
            @RequestBody PageRequest pageRequest) {
        PageResponse<ResponseLetterJOOQRepository.ResponseLetterRow> paginatedResponseLetters = responseLetterService.getPaginatedResponseLetters(
                pageRequest.page(),
                pageRequest.size(),
                pageRequest.sorts(),
                pageRequest.filters()
        );
        return ResponseEntity.ok(paginatedResponseLetters);
    }
}

