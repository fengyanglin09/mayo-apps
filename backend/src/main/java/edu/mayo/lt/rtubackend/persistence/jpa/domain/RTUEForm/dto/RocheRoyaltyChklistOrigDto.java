package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RequestOrig;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RocheRoyaltyChklistOrig;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RocheRoyaltyDef;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.RocheRoyaltyDefRepository;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.util.EFormProcessingUtil.convertToBoolean;

/**
 * DTO for {@link RocheRoyaltyChklistOrig}
 */
@Value
public class RocheRoyaltyChklistOrigDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @NotNull
    RequestOrigDto requestOrig;
    String value;



    public static List<RocheRoyaltyChklistOrig> eFormToRocheRoyaltyChklistOrigList(Eform eform, RocheRoyaltyDefRepository rocheRoyaltyDefRepository, RequestOrig requestOrig) {

        if(convertToBoolean(eform.getPCRbasedYes())) {
            //get rrDefList
            List<RocheRoyaltyDef> rrDefList = rocheRoyaltyDefRepository.findAllByActive(true);

            return rrDefList.stream().map(rrDef ->{
                RocheRoyaltyChklistOrig rrChkOrig = new RocheRoyaltyChklistOrig();

                rrChkOrig.setRocheRoyaltyDef(rrDef);
                rrChkOrig.setUpdtUser(eform.getLANID4());
                rrChkOrig.setUpdtTime(Instant.now());
                rrChkOrig.setRequestOrig(requestOrig);
                rrChkOrig.setValue(
                        rrDef.getType().equalsIgnoreCase("text") ?
                                eform.getRocheRoyaltyMap().get(rrDef.getEformField().toUpperCase().trim()) :
                                String.valueOf(convertToBoolean(eform.getRocheRoyaltyMap()
                                        .get(rrDef.getEformField().toUpperCase().trim())))
                );
                return rrChkOrig;
            }).toList();


        }

        return List.of();
    }

}


