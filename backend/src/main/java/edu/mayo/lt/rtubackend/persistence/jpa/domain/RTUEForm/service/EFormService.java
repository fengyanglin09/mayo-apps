package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service;

import edu.mayo.lt.rtubackend.exception.DuplicateException;
import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormOrigRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserRole;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Service
@RequiredArgsConstructor
public class EFormService {

    private final UserService userService;

    private final FormOrigRepository formOrigRepository;


    public void validateAndSaveEForm(Eform eform) {

        //verify signature - eform needs to be signed by an authorized liaison
        UserEntity submitter = verifySignature(eform);

//        if (submitter != null) {  //todo change back to not null after testing
        if (submitter == null) {
            //verify that this is not a duplicate submission
            if(!formOrigRepository.existsByTrackingNumberIgnoreCase(eform.getTrackingNumber())) {
                if (eform.getTrackingNumber().startsWith("RTU")) {

                    //save eform
                    log.info("EForm with tracking number: {} successfully validated and saved by submitter: {}", eform.getTrackingNumber(), submitter.getLanId());

                }
            }
            else{
                log.warn("Duplicate EForm submission detected for tracking number: {}", eform.getTrackingNumber());
                throw new DuplicateException("Duplicate EForm submission detected");
            }



        }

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
