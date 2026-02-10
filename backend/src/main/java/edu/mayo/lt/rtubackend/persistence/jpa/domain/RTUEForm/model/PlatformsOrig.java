package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "PlatformsOrig", schema = "dbo")
public class PlatformsOrig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 30)
    @NotNull
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @NotNull
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @NotNull
    @Column(name = "luminex", nullable = false)
    private Boolean luminex = false;

    @NotNull
    @Column(name = "nucleicAcids", nullable = false)
    private Boolean nucleicAcids = false;

    @NotNull
    @Column(name = "clickIt", nullable = false)
    private Boolean clickIt = false;

    @NotNull
    @Column(name = "enzymatic", nullable = false)
    private Boolean enzymatic = false;

    @NotNull
    @Column(name = "bridged", nullable = false)
    private Boolean bridged = false;

    @NotNull
    @Column(name = "trackerSys", nullable = false)
    private Boolean trackerSys = false;

    @NotNull
    @Column(name = "prolongGold", nullable = false)
    private Boolean prolongGold = false;

    @NotNull
    @Column(name = "bioprdictive", nullable = false)
    private Boolean bioprdictive = false;

    @NotNull
    @Column(name = "\"none\"", nullable = false)
    private Boolean none = false;

    @OneToMany(mappedBy = "platformsOrig")
    private Set<RequestOrig> requestOrigs = new LinkedHashSet<>();

}
