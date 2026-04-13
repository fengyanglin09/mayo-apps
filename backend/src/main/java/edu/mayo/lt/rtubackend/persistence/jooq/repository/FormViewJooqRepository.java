package edu.mayo.lt.rtubackend.persistence.jooq.repository;


import edu.mayo.lt.rtubackend.common.model.PageRequest;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.util.JooqFilterUtils;
import edu.mayo.lt.rtubackend.persistence.jooq.util.JooqSortUtils;
import lombok.RequiredArgsConstructor;
import org.jooq.*;
import org.jooq.Record;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static edu.mayo.lt.generated.jooq.tables.FormView.FORM_VIEW;
import static org.jooq.impl.DSL.*;

@Repository
@RequiredArgsConstructor
public class FormViewJooqRepository {

    private final DSLContext dslContext;

    public record FormViewRow(
            Long id,
            String type,
            String trackingNumber,
            Long preliminaryId,
            Long requestId,
            LocalDateTime submittedDt,
            LocalDateTime propSubDt,
            String testName,
            String consultantSiteId,
            String consultantSiteName,
            String consultantOtherSite,
            String consultantName,
            String consultantLanId,
            String consultant2SiteId,
            String consultant2SiteName,
            String consultant2OtherSite,
            String consultant2Name,
            String consultant2LanId,
            String submitterName,
            String submitterLanId,
            String liaisonAssigName,
            String liaisonAssigLanId,
            Boolean regulatoryAssigned,
            Long priorityId,
            Long phaseDefId,
            String phase,
            Boolean monitorApp,
            String testType,
            String sendOut,
            String relatedSearches,
            Boolean fdaApproved,
            Boolean pcrBasedTest,
            Boolean mlpaBasedTest,
            Boolean luminexPlatform,
            LocalDateTime regulatoryDueDt,
            String notes,
            Boolean informedConsentNeeded,
            Boolean informedConsentCompleted,
            Long productUseId,
            String analytes,
            String monitorAppDesc
    ) {}



    public List<FormViewRow> findAllFormsWithRegulatoryAssigned() {
        return dslContext.select()
                .from(FORM_VIEW)
                .where(FORM_VIEW.REGULATORYASSIGNED.eq(true))
                .orderBy(FORM_VIEW.PROPSUBDT.desc())
                .fetch(FormViewJooqRepository::mapRecordToFormViewRow);
    }

    /**
     * @user - lanId
     * @type
     * */
    public List<FormViewRow> findAllFormsByCurrentUserAndTypeWithMonitorApp(String lanId, String type) {
        if (lanId == null || lanId.isEmpty() || type == null || type.isEmpty()) {
            return List.of();
        }

        return dslContext.select()
                .from(FORM_VIEW)
                .where(
                        FORM_VIEW.TYPE.eq(type)
                                .and(
                                        FORM_VIEW.LIAISONASSIGLANID.eq(lanId)
//                                                .or(FORM_VIEW.CONSULTANTLANID.eq(lanId))
//                                                .or(FORM_VIEW.CONSULTANT2LANID.eq(lanId))
//                                                .or(FORM_VIEW.SUBMITTERLANID.eq(lanId))
                                )
                                .and(FORM_VIEW.MONITORAPP.eq(true))
                )
                .orderBy(FORM_VIEW.PROPSUBDT.desc())
                .fetch(FormViewJooqRepository::mapRecordToFormViewRow);
    }

    /**
     * @user - lanId
     * @type
     * @phase
     * */
    public List<FormViewRow> findAllFormsByCurrentUserAndTypeAndPhase(String lanId, String type, String phase) {
        if (lanId == null || lanId.isEmpty() || type == null || type.isEmpty() || phase == null || phase.isEmpty()) {
            return List.of();
        }

        return dslContext.select()
                .from(FORM_VIEW)
                .where(
                        FORM_VIEW.PHASE.like(phase + "%")
                                .and(FORM_VIEW.TYPE.eq(type))
                                .and(
                                        FORM_VIEW.LIAISONASSIGLANID.eq(lanId)
//                                                .or(FORM_VIEW.CONSULTANTLANID.eq(lanId))
//                                                .or(FORM_VIEW.CONSULTANT2LANID.eq(lanId))
//                                                .or(FORM_VIEW.SUBMITTERLANID.eq(lanId))
                                )
                )
                .orderBy(FORM_VIEW.PROPSUBDT.desc())
                .fetch(FormViewJooqRepository::mapRecordToFormViewRow);
    }

    /**
     *
     * page is zero-based (first page is 0).
     * size is the number of records per page.
     *
     * */
    public List<FormViewRow> findAllFormsByPhaseAndType(String phase, String type) {
        if (phase == null || phase.isEmpty() || type == null || type.isEmpty()) {
            return List.of();
        }

        return dslContext.select()
                .from(FORM_VIEW)
                .where(FORM_VIEW.PHASE.eq(phase).and(FORM_VIEW.TYPE.eq(type)))
                .orderBy(FORM_VIEW.PROPSUBDT.desc())
                .fetch(FormViewJooqRepository::mapRecordToFormViewRow);
    }

    /**
     * paginated method
     *
     * */

    public PageResponse<FormViewRow> findPaginatedForms(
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

        // ---- allow-lists (recommended; adjust to your API) ----
        final Set<String> allowedFilterFields = Set.of(
//                "phase", "type", "trackingNumber", "testName",
//                "priorityId", "requestId", "preliminaryId",
//                "consultantLanId", "submitterLanId",
//                "monitorApp", "fdaApproved",
//                "propSubDt", "submittedDt"
        );

        final Set<String> allowedSortFields = Set.of(
//                "propSubDt", "submittedDt", "trackingNumber",
//                "priorityId", "phase", "type", "testName"
        );

        // ---- build WHERE condition from filters ----
        final Condition condition = JooqFilterUtils.andAll(
                FORM_VIEW,
                filters,
                allowedFilterFields
        );

        // ---- count ----
        final Long totalItemsObj = dslContext
                .selectCount()
                .from(FORM_VIEW)
                .where(condition)
                .fetchOneInto(Long.class);

        final long totalItems = totalItemsObj == null ? 0L : totalItemsObj;

        if (totalItems == 0L) {
            return PageResponse.of(List.of(), page, size, 0L);
        }

        // ---- build ORDER BY (compound sorts) ----
        // Default order if no sorts provided: propSubDt desc (nulls last)
        List<SortField<?>> defaultOrder = new ArrayList<>();
        defaultOrder.addAll(JooqSortUtils.defaultNullsLastDesc(FORM_VIEW.PROPSUBDT));

        final List<SortField<?>> orderBy = JooqSortUtils.toOrderBy(
                FORM_VIEW,
                sorts,
                allowedSortFields,
                JooqSortUtils.NullsPolicy.LAST,
                defaultOrder,
                FORM_VIEW.ID.desc() // stable paging tie-breaker
        );

        // ---- SQL Server paging using ROW_NUMBER ----
        final Field<Integer> RN = field(name("rn"), Integer.class);

        final Table<?> numbered = dslContext
                .select(
                        rowNumber().over(orderBy(orderBy)).as("rn"),
                        FORM_VIEW.asterisk()
                )
                .from(FORM_VIEW)
                .where(condition)
                .asTable("x");

        // ---- fetch page ----
        List<FormViewRow> items = dslContext
                .selectFrom(numbered)
                .where(RN.between(fromRn, toRn))
                .orderBy(RN.asc())
                .fetch(FormViewJooqRepository::mapRecordToFormViewRow);

        return PageResponse.of(items, page, size, totalItems);
    }

    /**
     * Extracts a FormViewRow from a jOOQ Record.
     */
    private static FormViewRow mapRecordToFormViewRow(Record r) {
        return new FormViewRow(
                r.get(FORM_VIEW.ID),
                r.get(FORM_VIEW.TYPE),
                r.get(FORM_VIEW.TRACKINGNUMBER),
                r.get(FORM_VIEW.PRELIMINARYID),
                r.get(FORM_VIEW.REQUESTID),
                r.get(FORM_VIEW.SUBMITTEDDT, LocalDateTime.class),
                r.get(FORM_VIEW.PROPSUBDT, LocalDateTime.class),
                r.get(FORM_VIEW.TESTNAME),
                r.get(FORM_VIEW.CONSULTANTSITEID, String.class),
                r.get(FORM_VIEW.CONSULTANTSITENAME),
                r.get(FORM_VIEW.CONSULTANTOTHERSITE),
                r.get(FORM_VIEW.CONSULTANTNAME),
                r.get(FORM_VIEW.CONSULTANTLANID),
                r.get(FORM_VIEW.CONSULTANT2SITEID, String.class),
                r.get(FORM_VIEW.CONSULTANT2SITENAME),
                r.get(FORM_VIEW.CONSULTANT2OTHERSITE),
                r.get(FORM_VIEW.CONSULTANT2NAME),
                r.get(FORM_VIEW.CONSULTANT2LANID),
                r.get(FORM_VIEW.SUBMITTERNAME),
                r.get(FORM_VIEW.SUBMITTERLANID),
                r.get(FORM_VIEW.LIAISONASSIGNAME),
                r.get(FORM_VIEW.LIAISONASSIGLANID),
                r.get(FORM_VIEW.REGULATORYASSIGNED),
                r.get(FORM_VIEW.PRIORITYID),
                r.get(FORM_VIEW.PHASEDEFID),
                r.get(FORM_VIEW.PHASE),
                r.get(FORM_VIEW.MONITORAPP),
                r.get(FORM_VIEW.TESTTYPE),
                r.get(FORM_VIEW.SENDOUT),
                r.get(FORM_VIEW.RELATEDSEARCHES),
                r.get(FORM_VIEW.FDAAPPROVED),
                r.get(FORM_VIEW.PCRBASEDTEST),
                r.get(FORM_VIEW.MLPABASEDTEST),
                r.get(FORM_VIEW.LUMINEXPLATFORM),
                r.get(FORM_VIEW.REGULATORYDUEDT, LocalDateTime.class),
                r.get(FORM_VIEW.NOTES),
                r.get(FORM_VIEW.INFORMEDCONSENTNEEDED),
                r.get(FORM_VIEW.INFORMEDCONSENTCOMPLETED),
                r.get(FORM_VIEW.PRODUCTUSEID),
                r.get(FORM_VIEW.ANALYTES),
                r.get(FORM_VIEW.MONITORAPPDESC)
        );
    }

}
