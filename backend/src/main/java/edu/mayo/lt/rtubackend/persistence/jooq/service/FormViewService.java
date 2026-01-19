package edu.mayo.lt.rtubackend.persistence.jooq.service;


import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.repository.FormViewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class FormViewService {

    /* Phase defs */
    public static final String LICENSE_REVIEW_PHASE = "License Review";
    public static final String CLEARED_PHASE = "Cleared";
    public static final String ACTIVE_ALL_PHASE = "Active%";
    public static final String WAITING_FOR_PRIORITIZATION_PHASE = "Waiting for prioritization";
    public static final String TAKEN_OFF_LIST_PHASE = "Taken off List";

    //Form types
    public static final String RTU_FORM = "RTU";
    public static final String PRELIM_FORM = "prelim";

    private final FormViewRepository formViewRepository;


    public FormViewService(FormViewRepository formViewRepository) {
        this.formViewRepository = formViewRepository;

//        List<FormViewRepository.FormViewRow> forms = this.formViewRepository.findAllFormsByPhaseAndType(WAITING_FOR_PRIORITIZATION_PHASE, RTU_FORM);
//
//        PageResponse<FormViewRepository.FormViewRow> forms1 = this.formViewRepository.findPaginatedFormsByPhaseAndType(WAITING_FOR_PRIORITIZATION_PHASE, RTU_FORM, 1, 10);
//
//        int i = 0;
    }


//    public PageResponse<FormViewRepository.FormViewRow> getFormViewsByPhaseAndTypePaginated(String phasePattern, String formType, int page, int size) {
//        return formViewRepository.findPaginatedFormsByPhaseAndType(phasePattern, formType, page, size);
//    }


}
