package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.controller;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.ProductUseDef;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/detailed-form")
public class DetailedFormPageController {

    private final RequestService requestService;
    private final RtuQuestionService rtuQuestionService;
    private final LinkService linkService;
    private final SiteService siteService;
    private final DivisionService divisionService;
    private final LaboratoryService laboratoryService;
    private final ProductUseDefService productUseDefService;
    private final CliaClassificationDefService cliaClassificationDefService;
    private final InstrumentClassificationDefService instrumentClassificationDefService;


    @GetMapping("/request/{id}")
    public ResponseEntity<RequestDto> getRequestById(@PathVariable Long id) {
        RequestDto requestDto = requestService.getRequestById(id);
        return ResponseEntity.ok(requestDto);
    }


    @GetMapping("/rtu-questions")
    public List<RTUQuestionDto> getAllRTUQuestions() {
        return rtuQuestionService.findAllRTUQuestions();
    }


    @GetMapping("/links/{id}/{type}")
    public ResponseEntity<LinkDto> getLinkByIdAndType(
            @PathVariable Long id,
            @PathVariable String type) {
        LinkDto link = linkService.getLinkByIdAndType(id, type);
        return ResponseEntity.ok(link);
    }

    @GetMapping("/sites")
    public ResponseEntity<List<SiteDto>> getAllSites() {
        List<SiteDto> sites = siteService.getAllSites();
        return ResponseEntity.ok(sites);
    }

    @GetMapping("/divisions")
    public ResponseEntity<List<DivisionDto>> getAllDivisions() {
        List<DivisionDto> divisions = divisionService.getAllDivisions();
        return ResponseEntity.ok(divisions);
    }

    @GetMapping("/laboratories")
    public ResponseEntity<List<LaboratoryDto>> getAllLaboratories() {
        return ResponseEntity.ok(laboratoryService.findAll());
    }

    @GetMapping("/product-use-defs")
    public ResponseEntity<List<ProductUseDefDto>> getAllProductUseDefs() {
        List<ProductUseDefDto> productUseDefs = productUseDefService.getAllProductUseDefs();
        return ResponseEntity.ok(productUseDefs);
    }

    @GetMapping("/clia-classification-defs")
    public ResponseEntity<List<CliaClassificationDefDto>> getAllCliaClassificationDefs() {
        List<CliaClassificationDefDto> defs = cliaClassificationDefService.getAllCliaClassificationDefs();
        return ResponseEntity.ok(defs);
    }

    @GetMapping("/instrument-classification-defs")
    public ResponseEntity<List<InstrumentClassificationDefDto>> getAllInstrumentClassificationDefs() {
        List<InstrumentClassificationDefDto> defs = instrumentClassificationDefService.getAllInstrumentClassificationDefs();
        return ResponseEntity.ok(defs);
    }

}
