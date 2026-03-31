package edu.mayo.lt.rtubackend.api.controller;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.GeneratedResponseLetterDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.GeneratedResponseLetterService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/generated-response-letters")
@RequiredArgsConstructor
public class GeneratedResponseLetterController {

    private final GeneratedResponseLetterService generatedResponseLetterService;

    @GetMapping
    public ResponseEntity<List<GeneratedResponseLetterDto>> getAllGeneratedResponseLetters() {
        return ResponseEntity.ok(generatedResponseLetterService.getAllGeneratedResponseLetters());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneratedResponseLetterDto> getGeneratedResponseLetterById(@PathVariable Long id) {
        GeneratedResponseLetterDto dto = generatedResponseLetterService.getGeneratedResponseLetterById(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/form/{formId}")
    public ResponseEntity<List<GeneratedResponseLetterDto>> getGeneratedResponseLettersByFormId(@PathVariable Long formId) {
        return ResponseEntity.ok(generatedResponseLetterService.getGeneratedResponseLettersByFormId(formId));
    }

    @PostMapping
    public ResponseEntity<GeneratedResponseLetterDto> createGeneratedResponseLetter(@RequestBody GeneratedResponseLetterDto dto, UserEntity user) {
        return ResponseEntity.ok(generatedResponseLetterService.createGeneratedResponseLetter(dto, user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneratedResponseLetterDto> updateGeneratedResponseLetter(
            @PathVariable Long id,
            @RequestBody GeneratedResponseLetterDto dto,
            UserEntity user) {
        return ResponseEntity.ok(generatedResponseLetterService.updateGeneratedResponseLetter(id, dto, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGeneratedResponseLetter(@PathVariable Long id) {
        generatedResponseLetterService.deleteGeneratedResponseLetter(id);
        return ResponseEntity.noContent().build();
    }
}