package edu.mayo.lt.rtubackend.persistence.jooq.api;


import edu.mayo.lt.rtubackend.common.model.PageRequest;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.repository.FormViewRepository;
import edu.mayo.lt.rtubackend.persistence.jooq.service.FormViewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/form-views")
@RequiredArgsConstructor
public class FormViewController {

    private final FormViewService formViewService;


    @PostMapping("/page")
    public ResponseEntity<PageResponse<FormViewRepository.FormViewRow>> getPaginatedFormViews(
            @RequestBody PageRequest request
    ) {
        PageResponse<FormViewRepository.FormViewRow> paginatedForms = formViewService.getPaginatedForms(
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

}
