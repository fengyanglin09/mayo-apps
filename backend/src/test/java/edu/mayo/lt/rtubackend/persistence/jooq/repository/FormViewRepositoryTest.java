package edu.mayo.lt.rtubackend.persistence.jooq.repository;


import edu.mayo.lt.rtubackend.common.model.PageResponse;
import org.jooq.DSLContext;
import org.jooq.Record;
import org.jooq.Result;
import org.jooq.Table;
import org.jooq.impl.DSL;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;



@SpringBootTest
@ActiveProfiles("test") // or whatever profile points to your real DB
@Disabled("Manual integration test against real database")
class FormViewRepositoryTest {

    @Autowired
    private DSLContext dslContext;
    @Autowired
    private FormViewRepository repository;

    @Test
    void findPaginatedForms_realDatabase_smokeTest() {
        List<PageResponse.Filter> filters = List.of(
                new PageResponse.Filter("phase", "Waiting for prioritization"),
                new PageResponse.Filter("Type", "RTU")
        );

        List<PageResponse.Sort> sorts = List.of(
                new PageResponse.Sort("propSubDt", "desc"),
                new PageResponse.Sort("priorityId", "asc")
        );

        PageResponse<FormViewRepository.FormViewRow> page =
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
