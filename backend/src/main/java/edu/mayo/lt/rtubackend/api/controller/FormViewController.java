package edu.mayo.lt.rtubackend.api.controller;


import edu.mayo.lt.rtubackend.common.model.PageRequest;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.repository.FormViewJooqRepository;
import edu.mayo.lt.rtubackend.persistence.jooq.service.FormViewService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/form-views")
@RequiredArgsConstructor
public class FormViewController {

    private final FormViewService formViewService;


    @PostMapping("/page")
    public ResponseEntity<PageResponse<FormViewJooqRepository.FormViewRow>> getPaginatedFormViews(
            @RequestBody PageRequest request
    ) {
        PageResponse<FormViewJooqRepository.FormViewRow> paginatedForms = formViewService.getPaginatedForms(
                request.page(),
                request.size(),
                request.sorts(),
                request.filters()
        );

//        if(paginatedForms.items().isEmpty()) {
//            return ResponseEntity.notFound().build();
//        }
        return ResponseEntity.ok(paginatedForms);
    }

    @PostMapping("/regulatory-assigned")
    public ResponseEntity<List<FormViewJooqRepository.FormViewRow>> getAllFormsWithRegulatoryAssigned() {
        return ResponseEntity.ok(formViewService.getAllFormsWithRegulatoryAssigned());
    }

    @PostMapping("/by-user-type-monitor-app")
    public ResponseEntity<List<FormViewJooqRepository.FormViewRow>> getAllFormsByCurrentUserAndTypeWithMonitorApp(
            @RequestParam String type,
            UserEntity user
    ) {
        return ResponseEntity.ok(formViewService.getAllFormsByCurrentUserAndTypeWithMonitorApp(user.getLanId(), type));
    }

    @PostMapping("/by-user-type-phase")
    public ResponseEntity<List<FormViewJooqRepository.FormViewRow>> getAllFormsByCurrentUserAndTypeAndPhase(
            @RequestParam String type,
            @RequestParam String phase,
            UserEntity user
            ) {
        return ResponseEntity.ok(formViewService.getAllFormsByCurrentUserAndTypeAndPhase(user.getLanId(), type, phase));
    }
}
