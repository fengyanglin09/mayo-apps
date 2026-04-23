package edu.mayo.lt.rtubackend.api.controller;

import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageHeaderSectionDto;
import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageBodyEditDto;
import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageBodySectionDto;
import edu.mayo.lt.rtubackend.api.dto.RtuDetailPagePhaseHistoryDto;
import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageStatusSectionDto;
import edu.mayo.lt.rtubackend.api.service.detailedFormPage.DetailedFormPageBodySectionService;
import edu.mayo.lt.rtubackend.api.service.detailedFormPage.DetailedFormPageHeaderSectionService;
import edu.mayo.lt.rtubackend.api.service.detailedFormPage.DetailedFormPageStatusSectionService;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.common.model.TimeLineResponse;
import edu.mayo.lt.rtubackend.api.service.originalForm.OriginalFormService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;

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
    private final DetailedFormPageHeaderSectionService detailedFormPageService;
    private final DetailedFormPageBodySectionService detailedFormPageBodySectionService;
    private final DetailedFormPageStatusSectionService detailedFormPageStatusSectionService;
    private final FormService formService;
    private final OriginalFormService originalFormService;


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
    
    @GetMapping("/header-section/{formTrackingNumber}")
    public ResponseEntity<RtuDetailPageHeaderSectionDto> getDetailedFormHeaderSectionInfo(@PathVariable String formTrackingNumber) {
        RtuDetailPageHeaderSectionDto dto = detailedFormPageService.getDetailedFormHeaderSectionInfo(formTrackingNumber);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/status-section/{formTrackingNumber}")
    public ResponseEntity<RtuDetailPageStatusSectionDto> getDetailedFormStatusSection(@PathVariable String formTrackingNumber) {
        var dto = detailedFormPageStatusSectionService.getDetailedFormPageStatusSection(formTrackingNumber);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/body-section/{formTrackingNumber}")
    public ResponseEntity<RtuDetailPageBodySectionDto> getDetailedFormBodySection(@PathVariable String formTrackingNumber) {
        RtuDetailPageBodySectionDto dto = detailedFormPageBodySectionService.getDetailedFormBodySection(formTrackingNumber);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/body-edit/{formTrackingNumber}")
    public ResponseEntity<RtuDetailPageBodyEditDto> getDetailedFormBodyEdit(@PathVariable String formTrackingNumber) {
        RtuDetailPageBodyEditDto dto = detailedFormPageBodySectionService.getDetailedFormBodyEdit(formTrackingNumber);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/body-edit/{formTrackingNumber}")
    public ResponseEntity<RtuDetailPageBodyEditDto> updateDetailedFormBodyEdit(
            @RequestBody RtuDetailPageBodyEditDto dto,
            @PathVariable String formTrackingNumber,
            UserEntity user
    ) {
        RtuDetailPageBodyEditDto updated = detailedFormPageBodySectionService.updateDetailedFormBodyEdit(dto, formTrackingNumber, user);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/status-section/{formTrackingNumber}")
    public ResponseEntity<RtuDetailPageStatusSectionDto> updateDetailedFormStatusSection(
            @RequestBody RtuDetailPageStatusSectionDto dto,
            @PathVariable String formTrackingNumber,
            UserEntity user
    ) {
        var updated = detailedFormPageStatusSectionService.updateDetailedFormPageStatusSection(dto, formTrackingNumber, user);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    /**
     * this is sorted by the update time
     * */
    @GetMapping("/status-section/phase-history")
    public ResponseEntity<TimeLineResponse<RtuDetailPagePhaseHistoryDto>> getDetailedFormPhaseHistory(
            @RequestParam String trackingNumber,
            @RequestParam int offset,
            @RequestParam int limit
    ) {
        TimeLineResponse<RtuDetailPagePhaseHistoryDto> detailedFormPagePhaseHistory = detailedFormPageStatusSectionService.getDetailedFormPagePhaseHistory(trackingNumber, offset, limit);
        return ResponseEntity.ok(detailedFormPagePhaseHistory);
    }

    @GetMapping("/form-by-tracknumber/{trackingNumber}")
    public ResponseEntity<FormDto> getFormByTrackNumber(@PathVariable String trackingNumber) {
        FormDto dto = formService.getFormByTrackNumber(trackingNumber);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/header-section/{formTrackingNumber}")
    public ResponseEntity<RtuDetailPageHeaderSectionDto> updateDetailedFormHeaderSectionInfo(
            @RequestBody RtuDetailPageHeaderSectionDto dto,
            @PathVariable String formTrackingNumber,
            UserEntity user
    ) {
        
        RtuDetailPageHeaderSectionDto updated = detailedFormPageService.updateDetailedFormHeaderSectionInfo(dto, formTrackingNumber, user);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/original-form/{trackingNumber}")
    public ResponseEntity<RequestOrigFormDto> getOriginalFormByTrackingNumber(@PathVariable String trackingNumber) {
        RequestOrigFormDto dto = originalFormService.getByTrackingNumber(trackingNumber);
        return ResponseEntity.ok(dto);
    }
}
