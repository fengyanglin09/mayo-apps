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
@Table(name = "SpecialRequest", schema = "dbo")
public class SpecialRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "searchTypeId")
    private SearchType searchType;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 30)
    @Column(name = "source", length = 30)
    private String source;

    @Size(max = 50)
    @Column(name = "company", length = 50)
    private String company;

    @Size(max = 100)
    @Column(name = "address", length = 100)
    private String address;

    @Size(max = 50)
    @Column(name = "contactName", length = 50)
    private String contactName;

    @Size(max = 15)
    @Column(name = "contactPhone", length = 15)
    private String contactPhone;

    @Size(max = 100)
    @Column(name = "productName", length = 100)
    private String productName;

    @Lob
    @Column(name = "productDesc")
    private String productDesc;

    @Column(name = "developmentComplDt")
    private Instant developmentComplDt;

    @Column(name = "validationComplDt")
    private Instant validationComplDt;

    
    @ColumnDefault("0")
    @Column(name = "sentOutsideMayo", nullable = false)
    private Boolean sentOutsideMayo = false;

    @Lob
    @Column(name = "businessRelationship")
    private String businessRelationship;

    @Lob
    @Column(name = "relatedPatent")
    private String relatedPatent;

    @OneToMany(mappedBy = "specialRequest")
    private Set<Request> requests = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
