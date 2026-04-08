package edu.mayo.lt.rtubackend.api.controller;

import edu.mayo.lt.rtubackend.api.service.originalForm.OriginalFormService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RequestOrigFormDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/original-form")
public class OriginalFormController {

    private final OriginalFormService originalFormService;

    @GetMapping("/{trackingNumber}")
    public ResponseEntity<RequestOrigFormDto> getOriginalFormByTrackingNumber(@PathVariable String trackingNumber) {
        RequestOrigFormDto dto = originalFormService.getByTrackingNumber(trackingNumber);
        return ResponseEntity.ok(dto);
    }
}