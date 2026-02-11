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
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Column(name = "luminex", nullable = false)
    private Boolean luminex = false;

    @Column(name = "nucleicAcids", nullable = false)
    private Boolean nucleicAcids = false;

    @Column(name = "clickIt", nullable = false)
    private Boolean clickIt = false;

    @Column(name = "enzymatic", nullable = false)
    private Boolean enzymatic = false;

    @Column(name = "bridged", nullable = false)
    private Boolean bridged = false;

    @Column(name = "trackerSys", nullable = false)
    private Boolean trackerSys = false;

    @Column(name = "prolongGold", nullable = false)
    private Boolean prolongGold = false;


    @Column(name = "bioprdictive", nullable = false)
    private Boolean bioprdictive = false;


    @Column(name = "\"none\"", nullable = false)
    private Boolean none = false;

    @OneToMany(mappedBy = "platformsOrig")
    private Set<RequestOrig> requestOrigs = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
