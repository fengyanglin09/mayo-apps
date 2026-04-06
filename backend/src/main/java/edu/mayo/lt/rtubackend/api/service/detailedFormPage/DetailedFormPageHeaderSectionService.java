package edu.mayo.lt.rtubackend.api.service.detailedFormPage;


import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageHeaderSectionDto;
import edu.mayo.lt.rtubackend.exception.NotFoundException;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.enums.PersonType;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.FormService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;
import edu.mayo.lt.rtubackend.exception.ValidationException;

import static edu.mayo.lt.rtubackend.util.LocalTimeServiceUtil.parseStringToInstant;

@Service
@RequiredArgsConstructor
public class DetailedFormPageHeaderSectionService {

    private final FormRepository formRepository;
    private final FormService formService;
    private final PersonRepository personRepository;
    private final FormMergeRepository formMergeRepository;
    private final SiteRepository siteRepository;
    private final LaboratoryRepository laboratoryRepository;

    @Transactional(readOnly = true)
    public RtuDetailPageHeaderSectionDto getDetailedFormHeaderSectionInfo(String formTrackingNumber){
        Form form = formService.resolveUniqueFormByTrackingNumber(formTrackingNumber);

        List<Person> relatedPeople = personRepository.findByForm_Id(form.getId());

        Person consultant = relatedPeople.stream().filter(person -> person.getType()!=null && person.getType().equalsIgnoreCase(PersonType.CONSULTANT.getLabel())).findFirst()
                .orElse(null);

        Person additionalContact = relatedPeople.stream().filter(person -> person.getType()!=null &&  person.getType().equalsIgnoreCase(PersonType.OTHER.getLabel())).findFirst()
                .orElse(null);

        Person LiaisonAssig = relatedPeople.stream().filter(person -> person.getType()!=null &&  person.getType().equalsIgnoreCase(PersonType.LIAISON_ASSIG.getLabel())).findFirst()
                .orElse(null);

        List<RtuDetailPageHeaderSectionDto.MergedRtuFormDto> mergedRtuFormDtoList = formMergeRepository.findByForm_Id(form.getId())
                .stream().map(mergedForm -> {
                    String formTrackNumber = this.formRepository.findById(mergedForm.getRelatedForm().getId())
                            .map(Form::getTrackingNumber)
                            .orElseThrow(() -> new NotFoundException("Merged form not found with id: " + mergedForm.getRelatedForm().getId()));
                    return new RtuDetailPageHeaderSectionDto.MergedRtuFormDto(formTrackNumber);
                }).toList();


        return new RtuDetailPageHeaderSectionDto(
                Objects.nonNull(form.getTestName()) ? form.getTestName() : null,
                Objects.nonNull(form.getSubmittedDt()) ? form.getSubmittedDt().toString() : null,
                Objects.nonNull(form.getPropSubDt()) ? form.getPropSubDt().toString() : null,
                Objects.nonNull(consultant) ? consultant.getId() : null,
                Objects.nonNull(consultant) ? consultant.getLanId() : null,
                Objects.nonNull(consultant) ? consultant.getName() : null,
                Objects.nonNull(consultant) ? consultant.getPhone() : null,
                Objects.nonNull(consultant) ? consultant.getEmail() : null,
                Objects.nonNull(consultant) && Objects.nonNull(consultant.getSite()) ? consultant.getSite().getId() : null,
                Objects.nonNull(consultant) && Objects.nonNull(consultant.getLaboratory()) && Objects.nonNull(consultant.getLaboratory().getDivision()) ? consultant.getLaboratory().getDivision().getId() : null,
                Objects.nonNull(consultant) && Objects.nonNull(consultant.getLaboratory()) ? consultant.getLaboratory().getId() : null,
                Objects.nonNull(additionalContact) ? additionalContact.getId() : null,
                Objects.nonNull(additionalContact) ? additionalContact.getLanId() : null,
                Objects.nonNull(additionalContact) ? additionalContact.getOtherType() : null,
                Objects.nonNull(additionalContact) ? additionalContact.getName() : null,
                Objects.nonNull(additionalContact) ? additionalContact.getPhone() : null,
                Objects.nonNull(additionalContact) ? additionalContact.getEmail() : null,
                Objects.nonNull(LiaisonAssig) ? LiaisonAssig.getId() : null,
                Objects.nonNull(LiaisonAssig) ? LiaisonAssig.getLanId() : null,
                Objects.nonNull(LiaisonAssig) ? LiaisonAssig.getName() : null,
                Objects.nonNull(LiaisonAssig) ? LiaisonAssig.getPhone() : null,
                Objects.nonNull(LiaisonAssig) ? LiaisonAssig.getEmail() : null,
                mergedRtuFormDtoList
        );

    }



    @Transactional
    public RtuDetailPageHeaderSectionDto updateDetailedFormHeaderSectionInfo(RtuDetailPageHeaderSectionDto updateInfo, String formTrackingNumber, UserEntity user){
        // Resolve the form by tracking number, failing with a clear ValidationException if duplicates exist
        Form form = formService.resolveUniqueFormByTrackingNumber(formTrackingNumber);

        form.setTestName(updateInfo.submissionInfoTestName());

        // Only parse dates if a non-null value is provided; otherwise set null
        if (Objects.nonNull(updateInfo.submissionInfoSubmittedDate())) {
            form.setSubmittedDt(parseStringToInstant(updateInfo.submissionInfoSubmittedDate()));
        } else {
            form.setSubmittedDt(null);
        }

        if (Objects.nonNull(updateInfo.submissionInfoCompletionDate())) {
            form.setPropSubDt(parseStringToInstant(updateInfo.submissionInfoCompletionDate()));
        } else {
            form.setPropSubDt(null);
        }

        //update related people

        //update consultant info

        if (Objects.nonNull(updateInfo.primaryConsultantLanId())) { //if landId is provided

            form.clearPeopleWithType(PersonType.CONSULTANT.getLabel());

            Person person = new Person().setType(PersonType.CONSULTANT.getLabel())
                    .setUpdtUser(user.getLanId())
                    .setLanId(updateInfo.primaryConsultantLanId())
                    .setName(updateInfo.primaryConsultantName())
                    .setPhone(updateInfo.primaryConsultantPhone())
                    .setEmail(updateInfo.primaryConsultantEmail());

            if(Objects.nonNull(updateInfo.primaryConsultantSiteId())){
                person.setSite(siteRepository.findById(updateInfo.primaryConsultantSiteId()).orElse(null));
            }

            if(Objects.nonNull(updateInfo.primaryConsultantLaboratoryId())){
                person.setLaboratory(laboratoryRepository.findById(updateInfo.primaryConsultantLaboratoryId()).orElse(null));
            }

            form.addPerson(person);

        }

        //update additional contact
        if(Objects.nonNull(updateInfo.additionalContactLanId())){

            form.clearPeopleWithType(PersonType.OTHER.getLabel());

            Person person = new Person().setType(PersonType.OTHER.getLabel())
                    .setUpdtUser(user.getLanId())
                    .setLanId(updateInfo.additionalContactLanId())
                    .setOtherType(updateInfo.additionalContactJobTitle())
                    .setName(updateInfo.additionalContactName())
                    .setPhone(updateInfo.additionalContactPhone())
                    .setEmail(updateInfo.additionalContactEmail())
                    .setOtherType(updateInfo.additionalContactJobTitle());
                    ;

            form.addPerson(person);
        }

        //update liaison assigned
        if(Objects.nonNull(updateInfo.liaisonAssignedLanId())){
            form.clearPeopleWithType(PersonType.LIAISON_ASSIG.getLabel());

            Person person = new Person().setType(PersonType.LIAISON_ASSIG.getLabel())
                    .setUpdtUser(user.getLanId())
                    .setLanId(updateInfo.liaisonAssignedLanId())
                    .setName(updateInfo.liaisonAssignedName())
                    .setPhone(updateInfo.liaisonAssignedPhone())
                    .setEmail(updateInfo.liaisonAssignedEmail());

            form.addPerson(person);
        }

        // update the merged rtu forms
        // remove existing merges for this form, then insert unique new ones
        formMergeRepository.deleteByForm(form);
        formMergeRepository.flush();

        Set<Long> addedRelatedIds = new HashSet<>();
        for (RtuDetailPageHeaderSectionDto.MergedRtuFormDto mergedRtuForm : updateInfo.mergedRtuFormList()) {
            Form relatedForm = formService.resolveUniqueFormByTrackingNumber(mergedRtuForm.rtuTrackNumber());

            // skip self-merge
            if (Objects.equals(relatedForm.getId(), form.getId())) {
                continue;
            }

            // skip duplicates in the incoming list
            if (!addedRelatedIds.add(relatedForm.getId())) {
                continue;
            }

            FormMerge formMerge = new FormMerge().setForm(form).setRelatedForm(relatedForm).setUpdtUser(user.getLanId());
            formMergeRepository.save(formMerge);
        }


        form.setUpdtUser(user.getLanId());

        formRepository.save(form);

        return updateInfo;
    }



}
