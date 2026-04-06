package edu.mayo.lt.rtubackend.api.service.detailedFormPage;


import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageHeaderSectionDto;
import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageStatusSectionDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Form;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Person;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.enums.PersonType;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.PhaseDefRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.FormService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class DetailedFormPageStatusSectionService {

    private final FormRepository formRepository;
    private final FormService formService;
    private final PhaseDefRepository phaseDefRepository;

    @Transactional(readOnly = true)
    public RtuDetailPageStatusSectionDto getDetailedFormPageStatusSection(String formTrackingNumber) {
        Form form = this.formService.resolveUniqueFormByTrackingNumber(formTrackingNumber);

        RtuDetailPageStatusSectionDto.RtuPhaseOptionDto currentPhase = null;
        if (form.getStatus() != null && form.getStatus().getPhase() != null && form.getStatus().getPhase().getPhaseDef() != null) {
            currentPhase = new RtuDetailPageStatusSectionDto.RtuPhaseOptionDto(
                    form.getStatus().getPhase().getPhaseDef().getId(),
                    form.getStatus().getPhase().getPhaseDef().getPhase()
            );
        }

        List<RtuDetailPageStatusSectionDto.RtuPhaseOptionDto> phaseOptions = phaseDefRepository.findByActiveTrue().stream().map(phaseDef ->
                new RtuDetailPageStatusSectionDto.RtuPhaseOptionDto(
                        phaseDef.getId(),
                        phaseDef.getPhase()
                )
        ).toList();

        String phaseDesc = form.getStatus() != null && form.getStatus().getPhase() != null
                ? form.getStatus().getPhase().getPhaseDesc()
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
                currentPhase,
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


    @Transactional
    public RtuDetailPageStatusSectionDto updateDetailedFormPageStatusSection(RtuDetailPageStatusSectionDto updateDto, String formTrackingNumber, UserEntity user) {
        // Implementation for updating the status section of the detailed form page
        // This would involve validating the input, updating the Form entity, and saving it to the database
        // After updating, it would return the updated RtuDetailPageStatusSectionDto
        return null; // Placeholder return statement
    }


}
