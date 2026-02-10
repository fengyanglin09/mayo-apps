package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.controller;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.DivisionDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.LaboratoryDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.LabDivisionSiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lab-division-site")
@RequiredArgsConstructor
public class LabDivisionSiteController {

    private final LabDivisionSiteService service;

    @GetMapping("/laboratories")
    public List<LaboratoryDto> getLaboratories(@RequestParam(name = "active", required = false, defaultValue = "true") Boolean active) {
        return service.getLaboratories(active);
    }

    @GetMapping("/divisions")
    public List<DivisionDto> getDivisions(@RequestParam(name = "active", required = false, defaultValue = "true") Boolean active) {
        return service.getDivisions(active);
    }
}

