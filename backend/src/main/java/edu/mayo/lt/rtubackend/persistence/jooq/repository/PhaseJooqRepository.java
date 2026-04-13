package edu.mayo.lt.rtubackend.persistence.jooq.repository;


import edu.mayo.lt.generated.jooq.tables.Form;
import edu.mayo.lt.generated.jooq.tables.Phase;
import edu.mayo.lt.generated.jooq.tables.Phasedef;
import edu.mayo.lt.generated.jooq.tables.Status;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Record7;
import org.jooq.Table;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

import static org.jooq.impl.DSL.orderBy;

@Repository
@RequiredArgsConstructor
public class PhaseJooqRepository {

    private final DSLContext dslContext;


    public record PhaseRow(
            Long id,
            Long statusId,
            String phaseDefName,
            String updtUserLanId,
            Instant updtTime,
            String phaseDesc
    ){}


    public List<PhaseRow> getPhaseRowByOffsetAndLimit(String rtuTrackNumber, Integer offset, Integer limit) {


        System.out.println("getPhaseRowByOffsetAndLimit this = " + System.identityHashCode(this));
        System.out.println("getPhaseRowByOffsetAndLimit dslContext = " + dslContext);


        Field<Integer> rn = DSL.rowNumber().over(orderBy(Phase.PHASE.UPDT_TIME.desc())).as("rn");


        Table<Record7<Object, Long, String, String, Object, String, Integer>> rankedPhaseTable = dslContext.select(
                        Phase.PHASE.ID,
                        Phase.PHASE.STATUSID,
                        Phasedef.PHASEDEF.PHASE,
                        Phase.PHASE.UPDT_USER,
                        Phase.PHASE.UPDT_TIME,
                        Phase.PHASE.PHASEDESC,
                        rn
                )
                .from(Phase.PHASE)
                .leftJoin(Phasedef.PHASEDEF)
                .on(Phase.PHASE.PHASEDEFID.eq(Phasedef.PHASEDEF.ID.cast(Long.class)))
                .leftJoin(Status.STATUS)
                .on(Phase.PHASE.STATUSID.eq(Status.STATUS.ID.cast(Long.class)))
                .leftJoin(Form.FORM)
                .on(Form.FORM.STATUSID.eq(Status.STATUS.ID.cast(Long.class)))
                .where(Form.FORM.TRACKINGNUMBER.eq(rtuTrackNumber))
                .asTable("rankedPhase");

        return dslContext
                .select()
                .from(rankedPhaseTable)
                .where(
                        rankedPhaseTable.field("rn", Integer.class).between(offset + 1, offset + limit)
                )
                .orderBy(rankedPhaseTable.field("rn", Integer.class))
                .fetch(record ->
                        new PhaseRow(
                                record.get(Phase.PHASE.ID, Long.class),
                                record.get(Phase.PHASE.STATUSID, Long.class),
                                record.get(Phasedef.PHASEDEF.PHASE, String.class),
                                record.get(Phase.PHASE.UPDT_USER, String.class),
                                record.get(Phase.PHASE.UPDT_TIME, Instant.class),
                                record.get(Phase.PHASE.PHASEDESC, String.class)
                        )
                );


    }


    public  List<PhaseRow> getPhaseRowListByStatusId(Long statusId){

        List<PhaseRow> fetch = dslContext.select()
                .from(Phase.PHASE)
                .join(Phasedef.PHASEDEF)
                .on(Phase.PHASE.PHASEDEFID.eq(Phasedef.PHASEDEF.ID.cast(Long.class)))
                .where(Phase.PHASE.STATUSID.eq(statusId))
                .orderBy(Phase.PHASE.UPDT_TIME.desc())
                .fetch(
                        record ->
                                new PhaseRow(
                                        record.get(Phase.PHASE.ID, Long.class),
                                        record.get(Phase.PHASE.STATUSID, Long.class),
                                        record.get(Phasedef.PHASEDEF.PHASE, String.class),
                                        record.get(Phase.PHASE.UPDT_USER, String.class),
                                        record.get(Phase.PHASE.UPDT_TIME, Instant.class),
                                        record.get(Phase.PHASE.PHASEDESC, String.class)
                                )
                )
                ;

        return fetch;

    }

    public PhaseRow getLatestPhaseRowByStatusId(Long statusId){

        PhaseRow phaseRow = dslContext.select()
                .from(Phase.PHASE)
                .join(Phasedef.PHASEDEF)
                .on(Phase.PHASE.PHASEDEFID.eq(Phasedef.PHASEDEF.ID.cast(Long.class)))
                .where(Phase.PHASE.STATUSID.eq(statusId))
                .orderBy(Phase.PHASE.UPDT_TIME.desc())
                .fetchAny(
                        record ->
                                new PhaseRow(
                                        record.get(Phase.PHASE.ID, Long.class),
                                        record.get(Phase.PHASE.STATUSID, Long.class),
                                        record.get(Phasedef.PHASEDEF.PHASE, String.class),
                                        record.get(Phase.PHASE.UPDT_USER, String.class),
                                        record.get(Phase.PHASE.UPDT_TIME, Instant.class),
                                        record.get(Phase.PHASE.PHASEDESC, String.class)
                                )
                );

        return phaseRow;

    }

    @PostConstruct
    public void init() {
        System.out.println("PhaseJooqRepository init this = " + System.identityHashCode(this));
        System.out.println("PhaseJooqRepository init dslContext = " + dslContext);
    }

}
