package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Platform;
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

    public static Platform platformOrigToPlatform(PlatformsOrigDto platformsOrigDto){
        Platform platform = new Platform();

        platform.setUpdtUser(platformsOrigDto.getUpdtUser());
        platform.setLuminex(platformsOrigDto.getLuminex());
        platform.setNucleicAcids(platformsOrigDto.getNucleicAcids());
        platform.setClickIt(platformsOrigDto.getClickIt());
        platform.setEnzymatic(platformsOrigDto.getEnzymatic());
        platform.setBridged(platformsOrigDto.getBridged());
        platform.setTrackerSys(platformsOrigDto.getTrackerSys());
        platform.setProlongGold(platformsOrigDto.getProlongGold());
        platform.setBioprdictive(platformsOrigDto.getBioprdictive());
        platform.setNone(platformsOrigDto.getNone());

        return platform;
    }

}
