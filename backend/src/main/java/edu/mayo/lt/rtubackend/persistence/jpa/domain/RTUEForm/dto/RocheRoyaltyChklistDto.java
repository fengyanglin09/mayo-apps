package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RocheRoyaltyChklist;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RocheRoyaltyChklistOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link RocheRoyaltyChklist}
 */
@Value
public class RocheRoyaltyChklistDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    RequestDto requestid;
    String textValue;

    public static RocheRoyaltyChklist rocheRoyaltyChklistOrigToRocheRoyaltyChklist(RocheRoyaltyChklistOrig rocheRoyaltyChklistOrig){
        RocheRoyaltyChklist rocheRoyaltyChklist = new RocheRoyaltyChklist();

        rocheRoyaltyChklist.setUpdtUser(rocheRoyaltyChklistOrig.getUpdtUser());
        rocheRoyaltyChklist.setTextValue(rocheRoyaltyChklistOrig.getValue());
        rocheRoyaltyChklist.setRocheRoyaltyDefid(rocheRoyaltyChklistOrig.getRocheRoyaltyDef());

        return rocheRoyaltyChklist;
    }
}
