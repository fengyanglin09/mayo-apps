package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.PersonOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;
import org.springframework.util.StringUtils;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * DTO for {@link PersonOrig}
 */
@Value
public class PersonOrigDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @Size(max = 35)
    String type;
    @Size(max = 10)
    String lanId;
    @Size(max = 100)
    String name;
    @Size(max = 50)
    String phone;
    @Size(max = 100)
    String email;
    @Size(max = 100)
    String laboratory;
    @Size(max = 100)
    String division;
    @Size(max = 50)
    String otherType;
    @Size(max = 100)
    String otherSite;
    @Size(max = 100)
    String site;



    public static final String CONSULTANT = "Consultant";
    public static final String CONSULTANT2 = "Consultant2";
    public static final String SUBMITTER = "Submitter";
    public static final String LIAISON_SUBMITTER = "LiaisonSub";

    public static PersonOrigDto fromEntity(PersonOrig entity) {
        if (entity == null) {
            return null;
        }

        return new PersonOrigDto(
                entity.getId(),
                entity.getUpdtUser(),
                entity.getUpdtTime(),
                entity.getType(),
                entity.getLanId(),
                entity.getName(),
                entity.getPhone(),
                entity.getEmail(),
                entity.getLaboratory(),
                entity.getDivision(),
                entity.getOtherType(),
                entity.getOtherSite(),
                entity.getSite()
        );
    }
    
    public static PersonOrig eFormToConsultantOrig(Eform eform) {
        PersonOrig personOrig = new PersonOrig();
        
        personOrig.setType(CONSULTANT);
        personOrig.setUpdtUser(eform.getLANID4());

        personOrig.setName(eform.getNameConsultant1());
        personOrig.setLanId(eform.getLANID());
        personOrig.setPhone(eform.getPhoneConsultant1());
        personOrig.setEmail(eform.getEmail_address());
        personOrig.setLaboratory(eform.getLabConsultant1());
        personOrig.setDivision(eform.getDivConsultant1());
        personOrig.setSite(eform.getSiteConsultant1());
        personOrig.setOtherSite(eform.getOtherSiteConsultant1());
        
        return personOrig;
    }

    public static PersonOrig eFormToConsultant2Orig(Eform eform) {
        String name = eform.getNameConsultant2();
        if(!Objects.isNull(name) && !name.isBlank()) {
            PersonOrig personOrig = new PersonOrig();

            personOrig.setType(CONSULTANT2);
            personOrig.setUpdtUser(eform.getLANID4());
            personOrig.setName(eform.getNameConsultant2());
            personOrig.setLanId(eform.getLANID1());
            personOrig.setPhone(eform.getPhoneConsultant2());
            personOrig.setEmail(eform.getRcf1email_address());
            personOrig.setLaboratory(eform.getLabConsultant2());
            personOrig.setDivision(eform.getDivConsultant2());
            personOrig.setSite(eform.getSiteConsultant2());
            personOrig.setOtherSite(eform.getOtherSiteConsultant2());
            
            return personOrig;
        }
        
        return null;
    }

    //this is the devTechOrig
    public static PersonOrig eFormToAdditionalContactOrig(Eform eform) {

        String additionalContactType = eform.getAdditionalContactType();
        
        if(additionalContactType != null && !additionalContactType.isBlank()) {

            PersonOrig personOrig = new PersonOrig();
            personOrig.setType(additionalContactType);
            
            personOrig.setOtherType(eform.getAdditionalContactOtherType());
            
            personOrig.setUpdtUser(eform.getLANID4());
            
            personOrig.setName(eform.getNameDevTech());
            
            personOrig.setLanId(eform.getLANID3());

            personOrig.setPhone(eform.getPhoneDevTech());
            personOrig.setEmail(eform.getRcf3email_address());
            personOrig.setLaboratory("");
            personOrig.setDivision("");
            personOrig.setSite("");
        }

        return null;
    }


    public static PersonOrig eFormToSubmitterOrig(Eform eform) {
        PersonOrig personOrig = new PersonOrig();

        personOrig.setType(SUBMITTER);
        personOrig.setUpdtUser(eform.getLANID4());
        
        personOrig.setName(eform.getNameSubmitter());
        personOrig.setLanId(eform.getLANID2());
        personOrig.setPhone(eform.getPhoneSubmitter());
        personOrig.setEmail(eform.getRcf2email_address());
        personOrig.setLaboratory("");
        personOrig.setDivision("");
        personOrig.setSite("");
        return personOrig;
    }
    
    public static PersonOrig eFormToLiaisonOrig(Eform eform) {
        PersonOrig personOrig = new PersonOrig();

        personOrig.setUpdtUser(eform.getLANID4());
        personOrig.setName(eform.getLiaisonName());
        personOrig.setLanId(eform.getLANID4());
        personOrig.setPhone("");
        personOrig.setEmail("");
        personOrig.setLaboratory("");
        personOrig.setDivision("");
        personOrig.setSite("");
        
        return personOrig;
    }
    
    
}
