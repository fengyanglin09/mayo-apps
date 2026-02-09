package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.exception.DuplicateException;
import edu.mayo.lt.rtubackend.exception.ValidationException;
import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.LinkDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RocheRoyaltyChklistDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserRole;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.AssayDto.assayOrigToAssay;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.AssayOrigDto.eFormToAssayOrig;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.FormDto.formOrigToForm;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.FormOrigDto.eFormToFormOrig;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.PersonDto.personOrigToPerson;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.PersonOrigDto.*;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.PlatformDto.platformOrigToPlatform;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.PlatformsOrigDto.eFormToPlatformsOrig;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RequestDto.requestOrigToRequest;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RequestOrigDto.eformToRequestOrig;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RocheRoyaltyChklistDto.rocheRoyaltyChklistOrigToRocheRoyaltyChklist;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RocheRoyaltyChklistOrigDto.eFormToRocheRoyaltyChklistOrigList;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EFormService {

    private static final String DEFAULT_PHASE = "Waiting for prioritization";
    private static final String SEPARATOR = ",";

    private final UserService userService;

    private final FormOrigRepository formOrigRepository;

    private final AssayOrigRepository assayOrigRepository;

    private final PlatformsOrigRepository platformsOrigRepository;
    private final RequestOrigRepository requestOrigRepository;
    private final PersonOrigRepository personOrigRepository;

    private final RocheRoyaltyDefRepository rocheRoyaltyDefRepository;

    private final RocheRoyaltyChklistOrigRepository rocheRoyaltyChklistOrigRepository;

    private final AssayRepository assayRepository;

    private final PlatformRepository platformRepository;

    private final RequestRepository requestRepository;

    private final ProductUseDefRepository productUseDefRepository;

    private final AppPropertyRepository appPropertyRepository;

    private final StatusRepository statusRepository;
    private final FormRepository formRepository;

    private final PhaseDefRepository phaseDefRepository;

    private final PhaseRepository phaseRepository;

    private final LaboratoryRepository labRepo;

    private final SiteRepository siteRepo;

    private final PersonRepository personRepository;

    private final LinkRepository linkRepository;

    private final RocheRoyaltyChklistRepository rocheRoyaltyChklistRepository;

    public void validateAndSaveEForm(Eform eform) {

        //verify signature - eform needs to be signed by an authorized liaison
        UserEntity submitter = verifySignature(eform);

//        if (submitter != null) {  //todo change back to not null after testing
        if (submitter == null) {
            //verify that this is not a duplicate submission
            if(!formOrigRepository.existsByTrackingNumberIgnoreCase(eform.getTrackingNumber())) {
                if (eform.getTrackingNumber().startsWith("RTU")) {
                    saveEFormToDatabase(eform);
                    //save eform
                    log.info("EForm with tracking number: {} successfully validated and saved by submitter: {}", eform.getTrackingNumber(), submitter != null ? submitter.getLanId() : "N/A");
                }
            }
            else{
                log.warn("Duplicate EForm submission detected for tracking number: {}", eform.getTrackingNumber());
                throw new DuplicateException("Duplicate EForm submission detected");
            }
        }else{
            throw new ValidationException("EForm signature not varified for tracking number: {}" + eform.getTrackingNumber());
        }

    }


    //this method needs to be called within a transaction (a public method) to ensure that the entire save process is atomic and can be rolled back in case of any failure during the save operation. This is important to maintain data integrity and consistency in the database, especially when multiple related entities are being saved as part of the EForm submission process.
    private void saveEFormToDatabase(Eform eform) {
        // Map and save RequestOrig, AssayOrig, PlatformsOrig
        RequestOrig requestOrig = eformToRequestOrig(eform);
        AssayOrig savedAssayOrig = assayOrigRepository.save(eFormToAssayOrig(eform));
        requestOrig.setAssayOrig(savedAssayOrig);
        PlatformsOrig savedPlatformsOrig = platformsOrigRepository.save(eFormToPlatformsOrig(eform));
        requestOrig.setPlatformsOrig(savedPlatformsOrig);
        RequestOrig savedRequestOrig = requestOrigRepository.save(requestOrig);

        // Map and save FormOrig
        FormOrig formOrig = eFormToFormOrig(eform);
        formOrig.setRequestOrig(savedRequestOrig);
        FormOrig savedFormOrig = formOrigRepository.save(formOrig);

        // Save all PersonOrig related entities
        savePersonOrig(eFormToConsultantOrig(eform), savedFormOrig);
        savePersonOrig(eFormToConsultant2Orig(eform), savedFormOrig);
        savePersonOrig(eFormToSubmitterOrig(eform), savedFormOrig);
        savePersonOrig(eFormToAdditionalContactOrig(eform), savedFormOrig);
        savePersonOrig(eFormToLiaisonOrig(eform), savedFormOrig);

        // Save RocheRoyaltyChklistOrig list
        List<RocheRoyaltyChklistOrig> savedRocheRoyaltyChklistOrigs =
                rocheRoyaltyChklistOrigRepository.saveAll(
                        eFormToRocheRoyaltyChklistOrigList(eform, rocheRoyaltyDefRepository, savedRequestOrig)
                );

        // Map and save Request, Assay, Platform
        Request request = requestOrigToRequest(requestOrig);
        Assay savedAssay = assayRepository.save(assayOrigToAssay(savedAssayOrig));
        Platform savedPlatform = platformRepository.save(platformOrigToPlatform(savedPlatformsOrig));
        request.setAssay(savedAssay);
        request.setPlatforms(savedPlatform);
        requestRepository.save(request);

        // Map and save Form
        Form form = formOrigToForm(formOrig, productUseDefRepository, appPropertyRepository);
        form.setRequest(request);
        Status savedStatus = statusRepository.save(createStatus(form.getUpdtUser()));
        form.setStatus(savedStatus);
        Form savedForm = formRepository.save(form);

        // Save Phase
        savePhase(savedStatus, form.getUpdtUser());

        // Save all Person entities
        savePerson(personOrigToPerson(eFormToConsultantOrig(eform), labRepo, siteRepo), savedForm);
        savePerson(personOrigToPerson(eFormToConsultant2Orig(eform), labRepo, siteRepo), savedForm);
        savePerson(personOrigToPerson(eFormToSubmitterOrig(eform), labRepo, siteRepo), savedForm);
        savePerson(personOrigToPerson(eFormToAdditionalContactOrig(eform), labRepo, siteRepo), savedForm);
        savePerson(personOrigToPerson(eFormToLiaisonOrig(eform), labRepo, siteRepo), savedForm);

        // Save Kit and SOP links
        saveLinks(savedFormOrig.getKitURL(), savedForm, eFormToLiaisonOrig(eform).getUpdtUser());
        saveLinks(savedFormOrig.getSopURL(), savedForm, eFormToLiaisonOrig(eform).getUpdtUser());

        // Save RocheRoyaltyChklist
        List<RocheRoyaltyChklist> royaltyChklists = savedRocheRoyaltyChklistOrigs.stream()
                .map(RocheRoyaltyChklistDto::rocheRoyaltyChklistOrigToRocheRoyaltyChklist)
                .toList();
        rocheRoyaltyChklistRepository.saveAll(royaltyChklists);
    }

    // Helper methods for refactoring
    private void savePersonOrig(PersonOrig personOrig, FormOrig formOrig) {
        if (personOrig != null) {
            personOrig.setFormOrig(formOrig);
            personOrigRepository.save(personOrig);
        }
    }

    private void savePerson(Person person, Form form) {
        if (person != null) {
            person.setForm(form);
            personRepository.save(person);
        }
    }

    private void saveLinks(String urls, Form form, String updtUser) {
        if (urls != null && !urls.isBlank()) {
            Arrays.stream(urls.split(SEPARATOR, 0)).forEach(url -> {
                Link link = new Link();
                link.setType(LinkDto.TYPE_FORM);
                link.setForm(form);
                link.setLink(url);
                link.setUpdtUser(updtUser);
                linkRepository.save(link);
            });
        }
    }

    private Status createStatus(String updtUser) {
        Status status = new Status();
        status.setUpdtUser(updtUser);
        return status;
    }

    private void savePhase(Status status, String updtUser) {
        Phase phase = new Phase();
        phase.setStatus(status);
        phaseDefRepository.findByPhaseIgnoreCase(DEFAULT_PHASE).ifPresent(phase::setPhaseDef);
        phase.setUpdtUser(updtUser);
        phaseRepository.save(phase);
    }


    private UserEntity verifySignature(Eform eform) {

        Set<Object> allowedRoles = Set.of(UserRole.IT_ADMIN, UserRole.SYSADMIN, UserRole.IT_SUPPORT, UserRole.LIAISON);

        AtomicReference<UserEntity> liaison = new AtomicReference<>();

        if(eform.getAccepted().equals("true")) {

            //signature is lanid
            Optional.ofNullable(eform.getApproverSignature())
                    .ifPresentOrElse(
                            signature -> {
                                UserEntity userEntity = userService.getUserByLanId(signature)
                                        .orElseGet(()->{
                                            log.warn("No user found with lanId: {} for EForm approver signature.", signature);
                                            return null;
                                        });

                                if(!Objects.isNull(userEntity)) {
                                    if (userEntity.getRoles().stream().anyMatch(allowedRoles::contains)) {
                                        liaison.set(userEntity);
                                    }

                                }

                            },
                            () -> log.warn("EForm marked as accepted but no approver signature found.")
                    );

        }

        return liaison.get();
    }

}
