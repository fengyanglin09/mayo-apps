package edu.mayo.lt.rtubackend.persistence.jooq.repository;


import edu.mayo.lt.rtubackend.common.model.PageRequest;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.util.JooqFilterUtils;
import edu.mayo.lt.rtubackend.persistence.jooq.util.JooqSortUtils;
import lombok.RequiredArgsConstructor;
import org.jooq.*;
import org.jooq.Record;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static edu.mayo.lt.generated.jooq.Tables.RESPONSELETTER;
import static edu.mayo.lt.generated.jooq.tables.FormView.FORM_VIEW;
import static org.jooq.impl.DSL.*;


@Repository
@RequiredArgsConstructor
public class ResponseLetterJOOQRepository {

    private final DSLContext dslContext;

    public record ResponseLetterRow(
            Long id,
            String updtUser,
            java.time.Instant updtTime,
            String name,
            String template,
            Boolean active,
            String templateTxt
    ) {}


    public PageResponse<ResponseLetterRow> getResponseLetters(
            int page,
            int size,
            List<PageRequest.Sort> sorts,
            List<PageRequest.Filter> filters
    ) {

        // normalize inputs
        sorts = Objects.requireNonNullElse(sorts, List.of());
        filters = Objects.requireNonNullElse(filters, List.of());

        if (size <= 0 || page < 0) {
            return PageResponse.of(List.of(), page, size, 0L);
        }

        final int offset = page * size;
        final int fromRn = offset + 1;
        final int toRn = offset + size;

        final Set<String> allowedFilterFields = Set.of();
        final Set<String> allowedSortFields = Set.of();

        // build WHERE
        final Condition condition = JooqFilterUtils.andAll(
                RESPONSELETTER,
                filters,
                allowedFilterFields
        );

        // count
        final Long totalItemsObj = dslContext
                .selectCount()
                .from(RESPONSELETTER)
                .where(condition)
                .fetchOneInto(Long.class);

        final long totalItems = totalItemsObj == null ? 0L : totalItemsObj;

        if (totalItems == 0L) {
            return PageResponse.of(List.of(), page, size, 0L);
        }

        // Default sort
        ArrayList<SortField<?>> defaultOrder = new ArrayList<>();
        defaultOrder.addAll(JooqSortUtils.defaultNullsLastDesc(RESPONSELETTER.UPDT_TIME));

        final List<SortField<?>> orderBy = JooqSortUtils.toOrderBy(
                RESPONSELETTER,
                sorts,
                allowedSortFields,
                JooqSortUtils.NullsPolicy.LAST,
                defaultOrder,
                RESPONSELETTER.ID.desc() // stable paging tie-breaker
        );

        // create a temporary table field for row number
        final Field<Integer> RN = field(name("rn"), Integer.class);

        Table<Record> numbered = dslContext
                .select(
                        rowNumber().over(orderBy(orderBy)).as("rn"),
                        RESPONSELETTER.asterisk()
                )
                .from(RESPONSELETTER)
                .where(condition)
                .asTable("x");

        // fetch paginated results

        List<ResponseLetterRow> items = dslContext
                .selectFrom(numbered)
                .where(RN.between(fromRn, toRn))
                .orderBy(RN.asc())
                .fetch(ResponseLetterJOOQRepository::mapToResponseLetterRow);

        return PageResponse.of(items, page, size, totalItems);

    }

    /**
     * Extracts a ResponseLetterRow from a Record, handling potential nulls and type conversions as needed.
     */
    private static ResponseLetterRow mapToResponseLetterRow(Record record) {

        return new ResponseLetterRow(
                record.get(RESPONSELETTER.ID, Long.class),
                record.get(RESPONSELETTER.UPDT_USER),
                record.get(RESPONSELETTER.UPDT_TIME, Instant.class),
                record.get(RESPONSELETTER.NAME),
                record.get(RESPONSELETTER.TEMPLATE),
                record.get(RESPONSELETTER.ACTIVE),
                record.get(RESPONSELETTER.TEMPLATETXT)
        );

    }

}
