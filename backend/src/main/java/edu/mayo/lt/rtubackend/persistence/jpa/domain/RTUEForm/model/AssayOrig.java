package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "AssayOrig", schema = "dbo")
public class AssayOrig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    
    @ColumnDefault("0")
    @Column(name = "cghArray", nullable = false)
    private Boolean cghArray = false;

    
    @ColumnDefault("0")
    @Column(name = "cish", nullable = false)
    private Boolean cish = false;

    
    @ColumnDefault("0")
    @Column(name = "dnaSeq", nullable = false)
    private Boolean dnaSeq = false;

    
    @ColumnDefault("0")
    @Column(name = "elisa", nullable = false)
    private Boolean elisa = false;

    
    @ColumnDefault("0")
    @Column(name = "enzymaticAssay", nullable = false)
    private Boolean enzymaticAssay = false;

    
    @ColumnDefault("0")
    @Column(name = "fish", nullable = false)
    private Boolean fish = false;

    
    @ColumnDefault("0")
    @Column(name = "flowCytometry", nullable = false)
    private Boolean flowCytometry = false;

    
    @ColumnDefault("0")
    @Column(name = "genotyping", nullable = false)
    private Boolean genotyping = false;

    
    @ColumnDefault("0")
    @Column(name = "hplc", nullable = false)
    private Boolean hplc = false;

    
    @ColumnDefault("0")
    @Column(name = "immunoassay", nullable = false)
    private Boolean immunoassay = false;

    
    @ColumnDefault("0")
    @Column(name = "immunoFl", nullable = false)
    private Boolean immunoFl = false;

    
    @ColumnDefault("0")
    @Column(name = "massSpec", nullable = false)
    private Boolean massSpec = false;

    
    @ColumnDefault("0")
    @Column(name = "multiplexSpec", nullable = false)
    private Boolean multiplexSpec = false;

    
    @ColumnDefault("0")
    @Column(name = "pcr", nullable = false)
    private Boolean pcr = false;

    
    @ColumnDefault("0")
    @Column(name = "other", nullable = false)
    private Boolean other = false;

    @Size(max = 255)
    @Column(name = "description")
    private String description;

    
    @ColumnDefault("0")
    @Column(name = "culture", nullable = false)
    private Boolean culture = false;

    
    @ColumnDefault("0")
    @Column(name = "mlpa", nullable = false)
    private Boolean mlpa = false;

    
    @ColumnDefault("0")
    @Column(name = "nextGen", nullable = false)
    private Boolean nextGen = false;

//    @OneToMany(mappedBy = "assayOrig")
//    private Set<RequestOrig> requestOrigs = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
