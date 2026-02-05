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
@Table(name = "PreliminaryOrig", schema = "dbo")
public class PreliminaryOrig {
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

    @Lob
    @Column(name = "propEffort")
    private String propEffort;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "othersOfferingTest", nullable = false)
    private Boolean othersOfferingTest = false;

    @OneToMany(mappedBy = "preliminaryOrig")
    private Set<FormOrig> formOrigs = new LinkedHashSet<>();

}
