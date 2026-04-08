package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.PlatformsOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;
import java.util.Set;

import static edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.util.EFormProcessingUtil.convertToBoolean;

/**
 * DTO for {@link PlatformsOrig}
 */
@Value
public class PlatformsOrigDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @NotNull
    Boolean luminex;
    @NotNull
    Boolean nucleicAcids;
    @NotNull
    Boolean clickIt;
    @NotNull
    Boolean enzymatic;
    @NotNull
    Boolean bridged;
    @NotNull
    Boolean trackerSys;
    @NotNull
    Boolean prolongGold;
    @NotNull
    Boolean bioprdictive;
    @NotNull
    Boolean none;

    public static PlatformsOrigDto fromEntity(PlatformsOrig entity) {
        if (entity == null) {
            return null;
        }

        return new PlatformsOrigDto(
                entity.getId(),
                entity.getUpdtUser(),
                entity.getUpdtTime(),
                entity.getLuminex(),
                entity.getNucleicAcids(),
                entity.getClickIt(),
                entity.getEnzymatic(),
                entity.getBridged(),
                entity.getTrackerSys(),
                entity.getProlongGold(),
                entity.getBioprdictive(),
                entity.getNone()
        );
    }
    
    public static PlatformsOrig eFormToPlatformsOrig(Eform eform){
        PlatformsOrig platformsOrig = new PlatformsOrig();
        
        platformsOrig.setUpdtUser(eform.getLANID4());

        platformsOrig.setLuminex(convertToBoolean(eform.getLuminex()));
        platformsOrig.setNucleicAcids(convertToBoolean(eform.getNucleicAcids()));
        platformsOrig.setClickIt(convertToBoolean(eform.getClickIt()));
        platformsOrig.setEnzymatic(convertToBoolean(eform.getEnzymatic()));
        platformsOrig.setBridged(convertToBoolean(eform.getBridged()));
        platformsOrig.setTrackerSys(convertToBoolean(eform.getTrackerSys()));
        platformsOrig.setProlongGold(convertToBoolean(eform.getProlongGold()));
        platformsOrig.setBioprdictive(convertToBoolean(eform.getBioprdictive()));
        platformsOrig.setNone(convertToBoolean(eform.getNone()));
        
        return platformsOrig;
    }
    
}
