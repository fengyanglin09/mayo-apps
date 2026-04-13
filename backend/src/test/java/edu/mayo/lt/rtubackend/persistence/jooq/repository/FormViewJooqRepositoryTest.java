package edu.mayo.lt.rtubackend.persistence.jooq.repository;


import edu.mayo.lt.rtubackend.common.model.PageRequest;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;



@SpringBootTest(classes = FormViewRepositoryTestConfig.class)
@ActiveProfiles("test") // or whatever profile points to your real DB
@Disabled("Manual integration test against real database")
class FormViewJooqRepositoryTest {

    @Autowired
    private FormViewJooqRepository repository;

    @Test
    void findPaginatedForms_realDatabase_smokeTest() {
        List<PageRequest.Filter> filters = List.of(
                new PageRequest.Filter("phase", "Waiting for prioritization", null, null, PageRequest.Filter.ValueType.TEXT, PageRequest.Filter.Condition.CONTAINS),
                new PageRequest.Filter("Type", "RTU", null, null, PageRequest.Filter.ValueType.TEXT, PageRequest.Filter.Condition.CONTAINS)
        );

        List<PageRequest.Sort> sorts = List.of(
                new PageRequest.Sort("propSubDt", PageRequest.Sort.SortOrder.DESC),
                new PageRequest.Sort("priorityId", PageRequest.Sort.SortOrder.ASC)
        );

        PageResponse<FormViewJooqRepository.FormViewRow> page =
                repository.findPaginatedForms(0, 10, sorts, filters);

        // ---- Assertions (keep these light & safe) ----
        assertThat(page).isNotNull();
        assertThat(page.meta().page()).isEqualTo(0);
        assertThat(page.meta().size()).isEqualTo(10);
        assertThat(page.meta().totalItems()).isGreaterThanOrEqualTo(0);

        // Don’t assert exact counts or IDs on real data
        page.items().forEach(row -> {
            assertThat(row.phase()).isEqualTo("Waiting for prioritization");
            assertThat(row.type()).isEqualTo("RTU");
        });
    }
}
