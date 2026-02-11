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
@Table(name = "Roche_Royalty_Def", schema = "dbo")
public class RocheRoyaltyDef {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    
    @Lob
    @Column(name = "label", nullable = false)
    private String label;

    @Size(max = 15)
    
    @Column(name = "type", nullable = false, length = 15)
    private String type;

    @Size(max = 100)
    
    @Column(name = "category", nullable = false, length = 100)
    private String category;

    @Column(name = "categoryOrder")
    private Integer categoryOrder;

    @Column(name = "labelOrder")
    private Integer labelOrder;

    
    @Column(name = "active", nullable = false)
    private Boolean active = false;

    @Size(max = 100)
    @Column(name = "eformField", length = 100)
    private String eformField;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @OneToMany(mappedBy = "rocheRoyaltyDefid")
    private Set<RocheRoyaltyChklist> rocheRoyaltyChklists = new LinkedHashSet<>();

    @OneToMany
    private Set<RocheRoyaltyChklistOrig> rocheRoyaltyChklistOrigs = new LinkedHashSet<>();


    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }
}
