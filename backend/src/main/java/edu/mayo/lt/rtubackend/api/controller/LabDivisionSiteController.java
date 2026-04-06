package edu.mayo.lt.rtubackend.api.controller;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.DivisionDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.LaboratoryDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.SiteDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.DivisionService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.LaboratoryService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.SiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/lab-division-site")
@RequiredArgsConstructor
public class LabDivisionSiteController {

    private final SiteService siteService;
    private final DivisionService divisionService;
    private final LaboratoryService laboratoryService;

    @GetMapping("/laboratories")
    public List<LaboratoryDto> getLaboratories(@RequestParam(name = "active", required = false, defaultValue = "true") Boolean active) {
        return laboratoryService.getLaboratoriesByActive(active);
    }

    @GetMapping("/divisions")
    public List<DivisionDto> getDivisions(@RequestParam(name = "active", required = false, defaultValue = "true") Boolean active) {
        return divisionService.getDivisionsByActive(active);
    }

    @GetMapping("/divisions/by-site")
    public List<DivisionDto> getDivisionsBySite(@RequestParam(name = "siteId") Long siteId) {
        return divisionService.getAllActiveDivisionsBySiteId(siteId);
    }

    @GetMapping("/sites")
    public List<SiteDto> getSites(@RequestParam(name = "active", required = false, defaultValue = "true") Boolean active) {
        return this.siteService.getAllSitesByActive(active);
    }
    
    @GetMapping("/laboratories/by-division")
    public List<LaboratoryDto> getLaboratoriesByDivision(@RequestParam(name = "divisionId") Long divisionId) {
        return laboratoryService.getAllActiveLabsByDivisionId(divisionId);
    }
    
    

}

