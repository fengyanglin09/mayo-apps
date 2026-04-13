package edu.mayo.lt.rtubackend.persistence.jooq.service;


import edu.mayo.lt.rtubackend.common.model.PageRequest;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.repository.FormViewJooqRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FormViewService {

    //todo - clean up
//    /* Phase defs */
//    public static final String LICENSE_REVIEW_PHASE = "License Review";
//    public static final String CLEARED_PHASE = "Cleared";
//    public static final String ACTIVE_ALL_PHASE = "Active%";
//    public static final String WAITING_FOR_PRIORITIZATION_PHASE = "Waiting for prioritization";
//    public static final String TAKEN_OFF_LIST_PHASE = "Taken off List";
//
//    //Form types
//    public static final String RTU_FORM = "RTU";
//    public static final String PRELIM_FORM = "prelim";

    private final FormViewJooqRepository formViewJooqRepository;



    public PageResponse<FormViewJooqRepository.FormViewRow> getPaginatedForms(
            int page,
            int size,
            List<PageRequest.Sort> sorts,
            List<PageRequest.Filter> filters
    ) {
        return formViewJooqRepository.findPaginatedForms(page, size, sorts, filters);
    }


    public List<FormViewJooqRepository.FormViewRow> getAllFormsWithRegulatoryAssigned() {
        return formViewJooqRepository.findAllFormsWithRegulatoryAssigned();
    }

    public List<FormViewJooqRepository.FormViewRow> getAllFormsByCurrentUserAndTypeWithMonitorApp(String lanId, String type) {
        return formViewJooqRepository.findAllFormsByCurrentUserAndTypeWithMonitorApp(lanId, type);
    }

    public List<FormViewJooqRepository.FormViewRow> getAllFormsByCurrentUserAndTypeAndPhase(String lanId, String type, String phase) {
        return formViewJooqRepository.findAllFormsByCurrentUserAndTypeAndPhase(lanId, type, phase);
    }

}
