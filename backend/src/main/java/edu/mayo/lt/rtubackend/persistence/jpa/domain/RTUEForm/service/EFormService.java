package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.exception.DuplicateException;
import edu.mayo.lt.rtubackend.exception.ValidationException;
import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserRole;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.AssayOrigDto.eFormToAssayOrig;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.FormOrigDto.eFormToFormOrig;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.PersonOrigDto.*;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.PlatformsOrigDto.eFormToPlatformsOrig;
import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RequestOrigDto.eformToRequestOrig;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EFormService {

    private final UserService userService;

    private final FormOrigRepository formOrigRepository;

    private final AssayOrigRepository assayOrigRepository;

    private final PlatformsOrigRepository platformsOrigRepository;
    private final RequestOrigRepository requestOrigRepository;
    private final PersonOrigRepository personOrigRepository;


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
                    log.info("EForm with tracking number: {} successfully validated and saved by submitter: {}", eform.getTrackingNumber(), submitter.getLanId());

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


    //todo - finish this method
    //this method needs to be called within a transaction (a public method) to ensure that the entire save process is atomic and can be rolled back in case of any failure during the save operation. This is important to maintain data integrity and consistency in the database, especially when multiple related entities are being saved as part of the EForm submission process.
    private void saveEFormToDatabase(Eform eform) {


        RequestOrig requestOrig = eformToRequestOrig(eform);

        AssayOrig assayOrig = eFormToAssayOrig(eform);

        AssayOrig savedAssayOrig = assayOrigRepository.save(assayOrig);

        requestOrig.setAssayOrig(savedAssayOrig);

        PlatformsOrig platformsOrig = eFormToPlatformsOrig(eform);

        PlatformsOrig savedPlatformsOrig = platformsOrigRepository.save(platformsOrig);

        requestOrig.setPlatformsOrig(savedPlatformsOrig);

        RequestOrig savedRequestOrig = requestOrigRepository.save(requestOrig);


        FormOrig formOrig = eFormToFormOrig(eform);

        formOrig.setRequestOrig(savedRequestOrig);

        FormOrig saveFormOrig = formOrigRepository.save(formOrig);

        PersonOrig consultantOrig = eFormToConsultantOrig(eform);
        PersonOrig consultant2Orig = eFormToConsultant2Orig(eform);
        PersonOrig submitterOrigOrig = eFormToSubmitterOrig(eform);
        PersonOrig devTechOrig = eFormToAdditionalContactOrig(eform);
        PersonOrig liaisonOrig = eFormToLiaisonOrig(eform);

        consultantOrig.setFormOrig(saveFormOrig);
        personOrigRepository.save(consultantOrig);
        if(consultant2Orig != null){
            consultant2Orig.setFormOrig(saveFormOrig);
            personOrigRepository.save(consultant2Orig);
        }

        submitterOrigOrig.setFormOrig(saveFormOrig);
        personOrigRepository.save(submitterOrigOrig);
        if(devTechOrig != null){
            devTechOrig.setFormOrig(saveFormOrig);
            personOrigRepository.save(devTechOrig);
        }

        liaisonOrig.setFormOrig(saveFormOrig);
        personOrigRepository.save(liaisonOrig);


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
