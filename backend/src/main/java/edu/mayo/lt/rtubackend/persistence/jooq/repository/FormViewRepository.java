package edu.mayo.lt.rtubackend.persistence.jooq.repository;


import edu.mayo.lt.rtubackend.common.model.PageResponse;
import lombok.RequiredArgsConstructor;
import org.jooq.*;
import org.jooq.Record;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import static edu.mayo.lt.generated.jooq.tables.FormView.FORM_VIEW;
import static org.jooq.impl.DSL.*;

@Repository
@RequiredArgsConstructor
public class FormViewRepository {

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
                .fetch(r -> new FormViewRow(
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
                ));

    }


    public PageResponse<FormViewRow> findPaginatedFormsByPhaseAndType(
            String phase,
            String type,
            int page,
            int size
    ) {
        if (phase == null || phase.isBlank() || type == null || type.isBlank() || size <= 0 || page < 0) {
            return PageResponse.of(List.of(), page, size, 0);
        }

        final int offset = page * size;
        final int fromRn = offset + 1; //from row number
        final int toRn = offset + size; // to row number

        final Condition condition = FORM_VIEW.PHASE.eq(phase)
                .and(FORM_VIEW.TYPE.eq(type));

        final Long totalItemsObj = dslContext
                .selectCount()
                .from(FORM_VIEW)
                .where(condition)
                .fetchOneInto(Long.class);

        final long totalItems = totalItemsObj == null ? 0L : totalItemsObj;

        if (totalItems == 0L) {
            return PageResponse.of(List.of(), page, size, 0);
        }

        // SQL Server-friendly "NULLS LAST":
        // ORDER BY (propSubDt IS NULL) ASC, propSubDt DESC, id DESC
        final SortField<Integer> propSubDtNullsLast =
                when(FORM_VIEW.PROPSUBDT.isNull(), inline(1))
                        .otherwise(inline(0))
                        .asc();

        final Field<Integer> RN = field(name("rn"), Integer.class);

        final Select<Record> numbered = dslContext
                .select(
                        rowNumber().over(orderBy(
                                propSubDtNullsLast,
                                FORM_VIEW.PROPSUBDT.desc(),
                                FORM_VIEW.ID.desc()
                        )).as("rn"),
                        FORM_VIEW.asterisk()
                )
                .from(FORM_VIEW)
                .where(condition);

        List<FormViewRow> items = dslContext
                .selectFrom(numbered.asTable("x"))
                .where(RN.between(fromRn, toRn))
                .orderBy(RN.asc())
                .fetch(r -> new FormViewRow(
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
                ));

        return PageResponse.of(items, page, size, totalItems);
    }



}
