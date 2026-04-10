package edu.mayo.lt.rtubackend.api.service.originalForm;

import edu.mayo.lt.rtubackend.exception.NotFoundException;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OriginalFormService {

    private final FormOrigRepository formOrigRepository;
    private final RequestOrigRepository requestOrigRepository;
    private final AssayOrigRepository assayOrigRepository;
    private final PlatformsOrigRepository platformsOrigRepository;
    private final PersonOrigRepository personOrigRepository;
    private final RocheRoyaltyChklistOrigRepository rocheRoyaltyChklistOrigRepository;

    public RequestOrigFormDto getByTrackingNumber(String trackingNumber) {
        FormOrig formOrig = formOrigRepository.findByTrackingNumberIgnoreCase(trackingNumber)
                .orElseThrow(() -> new NotFoundException("Original form not found with tracking number: " + trackingNumber));

        RequestOrig requestOrig = formOrig.getRequestOrig() == null
                ? null
                : requestOrigRepository.findById(formOrig.getRequestOrig().getId()).orElse(null);

        AssayOrig assayOrig = requestOrig == null || requestOrig.getAssayOrig() == null
                ? null
                : assayOrigRepository.findById(requestOrig.getAssayOrig().getId()).orElse(null);

        PlatformsOrig platformsOrig = requestOrig == null || requestOrig.getPlatformsOrig() == null
                ? null
                : platformsOrigRepository.findById(requestOrig.getPlatformsOrig().getId()).orElse(null);

        List<PersonOrig> personOrigs = personOrigRepository.findByFormOrigId(formOrig.getId());

        PersonOrig consultant = findByType(personOrigs, PersonOrigDto.CONSULTANT);
        PersonOrig consultant2 = findByType(personOrigs, PersonOrigDto.CONSULTANT2);
        PersonOrig submitter = findByType(personOrigs, PersonOrigDto.SUBMITTER);
        PersonOrig additionalContact = findAdditionalContact(personOrigs);
        PersonOrig liaisonSub = findLiaisonSubmitter(personOrigs);

        List<OriginalFormRocheRoyaltyChecklistDto> rrChecklist = requestOrig == null
                ? List.of()
                : rocheRoyaltyChklistOrigRepository.findByRequestOrigId(requestOrig.getId()).stream()
                .sorted(Comparator
                        .comparing((RocheRoyaltyChklistOrig item) -> item.getRocheRoyaltyDef() == null ? null : item.getRocheRoyaltyDef().getCategoryOrder(), Comparator.nullsLast(Integer::compareTo))
                        .thenComparing(item -> item.getRocheRoyaltyDef() == null ? null : item.getRocheRoyaltyDef().getLabelOrder(), Comparator.nullsLast(Integer::compareTo)))
                .map(this::toChecklistDto)
                .toList();

        return new RequestOrigFormDto(
                "original",
                FormOrigDto.fromEntity(formOrig),
                RequestOrigDto.fromEntity(requestOrig),
                AssayOrigDto.fromEntity(assayOrig),
                PlatformsOrigDto.fromEntity(platformsOrig),
                defaultIfNull(PersonOrigDto.fromEntity(consultant)),
                PersonOrigDto.fromEntity(consultant2),
                defaultIfNull(PersonOrigDto.fromEntity(submitter)),
                defaultIfNull(PersonOrigDto.fromEntity(additionalContact)),
                defaultIfNull(PersonOrigDto.fromEntity(liaisonSub)),
                rrChecklist
        );
    }

    private PersonOrig findByType(List<PersonOrig> people, String type) {
        return people.stream()
                .filter(Objects::nonNull)
                .filter(person -> person.getType() != null && person.getType().equalsIgnoreCase(type))
                .findFirst()
                .orElse(null);
    }

    private PersonOrig findAdditionalContact(List<PersonOrig> people) {
        Set<String> knownTypes = Set.of(
                PersonOrigDto.CONSULTANT.toLowerCase(),
                PersonOrigDto.CONSULTANT2.toLowerCase(),
                PersonOrigDto.SUBMITTER.toLowerCase(),
                PersonOrigDto.LIAISON_SUBMITTER.toLowerCase()
        );

        return people.stream()
                .filter(Objects::nonNull)
                .filter(person -> person.getType() != null && !person.getType().isBlank())
                .filter(person -> !knownTypes.contains(person.getType().toLowerCase()))
                .findFirst()
                .orElse(null);
    }

    private PersonOrig findLiaisonSubmitter(List<PersonOrig> people) {
        PersonOrig typedLiaison = findByType(people, PersonOrigDto.LIAISON_SUBMITTER);
        if (typedLiaison != null) {
            return typedLiaison;
        }

        return people.stream()
                .filter(Objects::nonNull)
                .filter(person -> person.getType() == null || person.getType().isBlank())
                .findFirst()
                .orElse(null);
    }

    private OriginalFormRocheRoyaltyChecklistDto toChecklistDto(RocheRoyaltyChklistOrig entity) {
        String answer = entity.getValue();
        if (entity.getRocheRoyaltyDef() != null && "bit".equalsIgnoreCase(entity.getRocheRoyaltyDef().getType())) {
            answer = Boolean.parseBoolean(entity.getValue()) ? "Yes" : "No";
        }

        return new OriginalFormRocheRoyaltyChecklistDto(
                entity.getRocheRoyaltyDef() == null ? null : entity.getRocheRoyaltyDef().getCategory(),
                entity.getRocheRoyaltyDef() == null ? null : entity.getRocheRoyaltyDef().getLabel(),
                answer
        );
    }

    private PersonOrigDto defaultIfNull(PersonOrigDto dto) {
        if (dto != null) {
            return dto;
        }

        return new PersonOrigDto(null, null, null, null, null, "", "", "", "", "", null, null, null);
    }
}