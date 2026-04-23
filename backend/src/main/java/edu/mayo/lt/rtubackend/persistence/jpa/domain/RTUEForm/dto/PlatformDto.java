package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Platform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.PlatformsOrig;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;
import java.util.Set;

/**
 * DTO for {@link Platform}
 */
@Value
public class PlatformDto implements Serializable {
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
    Set<RequestDto> requests;

    public static PlatformDto fromEntity(Platform entity) {
        if (entity == null) {
            return null;
        }

        return new PlatformDto(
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
                entity.getNone(),
                null
        );
    }

    public static Platform platformOrigToPlatform(PlatformsOrig platformsOrig){
        Platform platform = new Platform();

        platform.setUpdtUser(platformsOrig.getUpdtUser());
        platform.setLuminex(platformsOrig.getLuminex());
        platform.setNucleicAcids(platformsOrig.getNucleicAcids());
        platform.setClickIt(platformsOrig.getClickIt());
        platform.setEnzymatic(platformsOrig.getEnzymatic());
        platform.setBridged(platformsOrig.getBridged());
        platform.setTrackerSys(platformsOrig.getTrackerSys());
        platform.setProlongGold(platformsOrig.getProlongGold());
        platform.setBioprdictive(platformsOrig.getBioprdictive());
        platform.setNone(platformsOrig.getNone());

        return platform;
    }

}
