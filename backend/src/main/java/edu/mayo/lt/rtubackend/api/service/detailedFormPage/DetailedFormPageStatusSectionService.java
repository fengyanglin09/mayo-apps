package edu.mayo.lt.rtubackend.api.service.detailedFormPage;


import edu.mayo.lt.rtubackend.api.dto.RtuDetailPagePhaseHistoryDto;
import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageStatusSectionDto;
import edu.mayo.lt.rtubackend.common.model.PageResponse;
import edu.mayo.lt.rtubackend.common.model.TimeLineResponse;
import edu.mayo.lt.rtubackend.persistence.jooq.repository.PhaseJooqRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.enums.PersonType;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.PhaseDefRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.PhaseRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.StatusRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.FormService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.PhaseService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
@Slf4j
public class DetailedFormPageStatusSectionService {

    private final FormRepository formRepository;
    private final FormService formService;
    private final PhaseDefRepository phaseDefRepository;
    private final PhaseRepository phaseRepository;
    private final PhaseService phaseService;
    private final PhaseJooqRepository phaseJooqRepository;

    @Transactional(readOnly = true)
    public RtuDetailPageStatusSectionDto getDetailedFormPageStatusSection(String formTrackingNumber) {
        Form form = this.formService.resolveUniqueFormByTrackingNumber(formTrackingNumber);

        RtuDetailPageStatusSectionDto.RtuPhaseOptionDto currentPhase = null;
        if (form.getStatus() != null && form.getStatus().getPhases() != null && form.getStatus().getLatestPhase().getPhaseDef() != null) {
            currentPhase = new RtuDetailPageStatusSectionDto.RtuPhaseOptionDto(
                    form.getStatus().getLatestPhase().getPhaseDef().getId(),
                    form.getStatus().getLatestPhase().getPhaseDef().getPhase()
            );
        }

        List<RtuDetailPageStatusSectionDto.RtuPhaseOptionDto> phaseOptions = phaseDefRepository.findByActiveTrue().stream().map(phaseDef ->
                new RtuDetailPageStatusSectionDto.RtuPhaseOptionDto(
                        phaseDef.getId(),
                        phaseDef.getPhase()
                )
        ).toList();

        String phaseDesc = form.getStatus() != null && form.getStatus().getPhases() != null
                ? form.getStatus().getLatestPhase().getPhaseDesc()
                : null;

        Instant finalDispositionDt = form.getStatus() != null ? form.getStatus().getFinalDispDt() : null;

        Instant licensingCompletionDt = form.getStatus() != null ? form.getStatus().getLicensingCompletionDt() : null;

        Person licensingMgr = form.getPeople().stream()
                .filter(person -> person.getType() != null && person.getType().equalsIgnoreCase(PersonType.LICENSE_MGR.getLabel()))
                .findAny().orElse(null);

        Person licensingMgrSec = form.getPeople().stream()
                .filter(person -> person.getType() != null && person.getType().equalsIgnoreCase(PersonType.LICENSE_MGR_SEC.getLabel()))
                .findAny().orElse(null);

        String statusNote = form.getStatus() != null ? form.getStatus().getNotes() : null;

        String relatedSearches = form.getDisposition() != null ? form.getDisposition().getRelatedSearches() : null;

        return new RtuDetailPageStatusSectionDto(
                currentPhase.id(),
                phaseOptions,
                phaseDesc,
                Objects.nonNull(finalDispositionDt) ? finalDispositionDt.toString() : null,
                Objects.nonNull(licensingCompletionDt) ? licensingCompletionDt.toString() : null,
                Objects.nonNull(licensingMgr) ? licensingMgr.getId() : null,
                Objects.nonNull(licensingMgr) ? licensingMgr.getLanId() : null,
                Objects.nonNull(licensingMgr) ? licensingMgr.getName() : null,
                Objects.nonNull(licensingMgr) ? licensingMgr.getPhone() : null,
                Objects.nonNull(licensingMgr) ? licensingMgr.getEmail() : null,
                Objects.nonNull(licensingMgrSec) ? licensingMgrSec.getId() : null,
                Objects.nonNull(licensingMgrSec) ? licensingMgrSec.getLanId() : null,
                Objects.nonNull(licensingMgrSec) ? licensingMgrSec.getName() : null,
                Objects.nonNull(licensingMgrSec) ? licensingMgrSec.getPhone() : null,
                Objects.nonNull(licensingMgrSec) ? licensingMgrSec.getEmail() : null,
                statusNote,
                relatedSearches
        );
    }


    @Transactional(readOnly = true)
    public TimeLineResponse<RtuDetailPagePhaseHistoryDto> getDetailedFormPagePhaseHistory(String trackingNumber, int offset, int limit) {


        List<PhaseJooqRepository.PhaseRow> phaseRowByOffsetAndLimit = this.phaseJooqRepository.getPhaseRowByOffsetAndLimit(trackingNumber, offset, limit);

        long phaseTotalCount = phaseRepository.countByStatus_Form_TrackingNumberIgnoreCase(trackingNumber);

        List<RtuDetailPagePhaseHistoryDto> rtuDetailPagePhaseHistoryDtos = phaseRowByOffsetAndLimit.stream()
                .map(phaseRow ->
                        RtuDetailPagePhaseHistoryDto.builder()
                                .id(phaseRow.id())
                                .statusId(phaseRow.statusId())
                                .phaseName(phaseRow.phaseDefName())
                                .updtUser(phaseRow.updtUserLanId())
                                .updtTime(phaseRow.updtTime().toString())
                                .phaseDesc(phaseRow.phaseDesc())
                                .build()

                ).toList();

        List<TimeLineResponse.TimelineEvent> timelineEvents = phaseRowByOffsetAndLimit.stream().map(phaseRow -> new TimeLineResponse.TimelineEvent(
                phaseRow.id(),
                phaseRow.phaseDefName(),
                phaseRow.phaseDesc(),
                phaseRow.updtUserLanId(),
                phaseRow.updtTime().toString(),
                null
        )).toList();


        return new TimeLineResponse<RtuDetailPagePhaseHistoryDto>(
                rtuDetailPagePhaseHistoryDtos,
                timelineEvents,
                new TimeLineResponse.Meta(
                        phaseTotalCount
                ));

    }


    @Transactional
    public RtuDetailPageStatusSectionDto updateDetailedFormPageStatusSection(RtuDetailPageStatusSectionDto updateDto, String formTrackingNumber, UserEntity user) {
        // Implementation for updating the status section of the detailed form page
        // This would involve validating the input, updating the Form entity, and saving it to the database
        // After updating, it would return the updated RtuDetailPageStatusSectionDto

        Form form = this.formService.resolveUniqueFormByTrackingNumber(formTrackingNumber);

        //update related search in disposition
        if(Objects.nonNull(form.getDisposition())){
            form.getDisposition().setRelatedSearches(updateDto.relatedSearch()).setUpdtUser(user.getLanId());
        }else{
            form.setDisposition(new Disposition().setRelatedSearches(updateDto.relatedSearch()).setUpdtUser(user.getLanId()));
        }

        //update status - notes, diposition date, lisensse complete date
        if(Objects.nonNull(form.getStatus())){
            form.getStatus().setNotes(Objects.nonNull(updateDto.statusNote()) ? updateDto.statusNote() : null);
            form.getStatus().setFinalDispDt(Objects.nonNull(updateDto.finalDispositionDate()) ? Instant.parse(updateDto.finalDispositionDate()) : null);
            form.getStatus().setLicensingCompletionDt(Objects.nonNull(updateDto.licensingCompletionDate()) ? Instant.parse(updateDto.licensingCompletionDate()) : null);
        }else{

            Status status = new Status().setForm(form)
                    .setNotes(Objects.nonNull(updateDto.statusNote()) ? updateDto.statusNote() : null)
                    .setFinalDispDt(Objects.nonNull(updateDto.finalDispositionDate()) ? Instant.parse(updateDto.finalDispositionDate()) : null)
                    .setLicensingCompletionDt(Objects.nonNull(updateDto.licensingCompletionDate()) ? Instant.parse(updateDto.licensingCompletionDate()) : null);
            form.setStatus(status);
        }

        //update phase - adding new phase
        Phase phaseWithPhaseDef = this.phaseService.createPhaseWithPhaseDef(updateDto.rtuPhaseId(), user.getLanId(), updateDto.phaseDesc());
        form.getStatus().addPhase(phaseWithPhaseDef);

        //update 1st and 2nd managers
        if(Objects.nonNull(updateDto.licensingManagerLanId())){
            form.clearPeopleWithType(PersonType.LICENSE_MGR.getLabel());

            Person licenseMgr = new Person().setType(PersonType.LICENSE_MGR.getLabel())
                    .setUpdtUser(user.getLanId())
                    .setLanId(updateDto.licensingManagerLanId())
                    .setName(updateDto.licensingManagerName())
                    .setPhone(updateDto.licensingManagerPhone())
                    .setEmail(updateDto.licensingManagerEmail());

            form.addPerson(licenseMgr);

        }

        if(Objects.nonNull(updateDto.secondLicensingManagerLanId())){
            form.clearPeopleWithType(PersonType.LICENSE_MGR_SEC.getLabel());

            Person secLicenseMgr = new Person().setType(PersonType.LICENSE_MGR_SEC.getLabel())
                    .setUpdtUser(user.getLanId())
                    .setLanId(updateDto.secondLicensingManagerLanId())
                    .setName(updateDto.secondLicensingManagerName())
                    .setPhone(updateDto.secondLicensingManagerPhone())
                    .setEmail(updateDto.secondLicensingManagerEmail());

            form.addPerson(secLicenseMgr);
        }

        form.setUpdtUser(user.getLanId());

        formRepository.save(form);

        return updateDto;

    }


    @PostConstruct
    public void init() {
        System.out.println("Service phaseJooqRepository = " + System.identityHashCode(phaseJooqRepository));
    }

}
