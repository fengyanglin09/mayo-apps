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
    @NotNull
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @NotNull
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "cghArray", nullable = false)
    private Boolean cghArray = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "cish", nullable = false)
    private Boolean cish = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "dnaSeq", nullable = false)
    private Boolean dnaSeq = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "elisa", nullable = false)
    private Boolean elisa = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "enzymaticAssay", nullable = false)
    private Boolean enzymaticAssay = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "fish", nullable = false)
    private Boolean fish = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "flowCytometry", nullable = false)
    private Boolean flowCytometry = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "genotyping", nullable = false)
    private Boolean genotyping = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "hplc", nullable = false)
    private Boolean hplc = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "immunoassay", nullable = false)
    private Boolean immunoassay = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "immunoFl", nullable = false)
    private Boolean immunoFl = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "massSpec", nullable = false)
    private Boolean massSpec = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "multiplexSpec", nullable = false)
    private Boolean multiplexSpec = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "pcr", nullable = false)
    private Boolean pcr = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "other", nullable = false)
    private Boolean other = false;

    @Size(max = 255)
    @Column(name = "description")
    private String description;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "culture", nullable = false)
    private Boolean culture = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "mlpa", nullable = false)
    private Boolean mlpa = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "nextGen", nullable = false)
    private Boolean nextGen = false;

//    @OneToMany(mappedBy = "assayOrig")
//    private Set<RequestOrig> requestOrigs = new LinkedHashSet<>();

}
