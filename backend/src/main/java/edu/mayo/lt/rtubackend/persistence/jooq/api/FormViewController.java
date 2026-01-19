package edu.mayo.lt.rtubackend.persistence.jooq.api;


import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.repository.FormViewRepository;
import edu.mayo.lt.rtubackend.persistence.jooq.service.FormViewService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/form-views")
public class FormViewController {

    private final FormViewService formViewService;

    public FormViewController(FormViewService formViewService) {
        this.formViewService = formViewService;
    }

//    @GetMapping
//    public PageResponse<FormViewRepository.FormViewRow> getFormViews(
//            @RequestParam(defaultValue = "1") int page,
//            @RequestParam(defaultValue = "10") int size,
//            @RequestParam(required = false) String phase,
//            @RequestParam(required = false) String type,
//            @RequestParam(required = false) String sortBy,
//            @RequestParam(required = false, defaultValue = "asc") String sortOrder,
//            @RequestParam(required = false) List<String> filters
//    ) {
//        // You can extend your service/repository to handle sorting and filters
//        // For now, just pass phase and type as filters
//        String phasePattern = phase != null ? phase : "";
//        String formType = type != null ? type : "";
//
//        // Sorting and filters can be handled in repository/service as needed
//        return formViewService.getFormViewsByPhaseAndTypePaginated(phasePattern, formType, page, size);
//    }

}
