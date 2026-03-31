package edu.mayo.lt.rtubackend.api.service.detailedFormPage;


import edu.mayo.lt.rtubackend.api.dto.RtuHeaderSectionDto;
import edu.mayo.lt.rtubackend.exception.NotFoundException;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Form;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Person;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormMergeRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DetailedFormPageHeaderSectionService {

    private final FormRepository formRepository;
    private final PersonRepository personRepository;
    private final FormMergeRepository formMergeRepository;

    public RtuHeaderSectionDto getDetailedFormHeaderSectionInfo(String formTrackingNumber){

        Form form = formRepository.findByTrackingNumberIgnoreCase(formTrackingNumber)
                .orElseThrow(() -> new NotFoundException("Form not found with tracking number: " + formTrackingNumber));

        List<Person> relatedPeople = personRepository.findByForm_Id(form.getId());

        Person consultant = relatedPeople.stream().filter(person -> hasType(person, "Consultant")).findFirst()
                .orElse(null);

        Person additionalContact = relatedPeople.stream().filter(person -> hasType(person, "Other")).findFirst()
                .orElse(null);

        Person LiaisonAssig = relatedPeople.stream().filter(person -> hasType(person, "LiaisonAssig")).findFirst()
                .orElse(null);

        List<RtuHeaderSectionDto.MergedRtuFormDto> mergedRtuFormDtoList = formMergeRepository.findByFormid_Id(form.getId())
                .stream().map(mergedForm -> {
                    String formTrackNumber = this.formRepository.findById(mergedForm.getRelatedFormid().getId())
                            .map(Form::getTrackingNumber)
                            .orElseThrow(() -> new NotFoundException("Merged form not found with id: " + mergedForm.getRelatedFormid().getId()));
                    return new RtuHeaderSectionDto.MergedRtuFormDto(formTrackNumber);
                }).toList();


        return new RtuHeaderSectionDto(
                Objects.nonNull(form.getId()) ? form.getId() : null,
                Objects.nonNull(form.getTestName()) ? form.getTestName() : null,
                Objects.nonNull(form.getSubmittedDt()) ? form.getSubmittedDt().toString() : null,
                Objects.nonNull(form.getPropSubDt()) ? form.getPropSubDt().toString() : null,
                Objects.nonNull(consultant) ? consultant.getId() : null,
                Objects.nonNull(consultant) ? consultant.getLanId() : null,
                Objects.nonNull(consultant) ? consultant.getName() : null,
                Objects.nonNull(consultant) ? consultant.getPhone() : null,
                Objects.nonNull(consultant) ? consultant.getEmail() : null,
                Objects.nonNull(consultant) && Objects.nonNull(consultant.getSite()) ? consultant.getSite().getName() : null,
                Objects.nonNull(consultant) && Objects.nonNull(consultant.getLaboratory()) && Objects.nonNull(consultant.getLaboratory().getDivision()) ? consultant.getLaboratory().getDivision().getName() : null,
                Objects.nonNull(consultant) && Objects.nonNull(consultant.getLaboratory()) ? consultant.getLaboratory().getName() : null,
                Objects.nonNull(additionalContact) ? additionalContact.getId() : null,
                Objects.nonNull(additionalContact) ? additionalContact.getLanId() : null,
                null, //todo - ask if this is still needed?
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

    private boolean hasType(Person person, String expectedType) {
        return person != null && person.getType() != null && person.getType().equalsIgnoreCase(expectedType);
    }

}
