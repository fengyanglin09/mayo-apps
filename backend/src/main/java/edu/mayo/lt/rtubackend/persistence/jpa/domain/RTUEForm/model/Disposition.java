package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Accessors(chain = true)
@Table(name = "Disposition", schema = "dbo")
public class Disposition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dlmpCategoryDefId")
    private CategoryDef dlmpCategoryDef;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mmvCategoryDefId")
    private CategoryDef mmvCategoryDef;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    
    @ColumnDefault("0")
    @Column(name = "monitorApp", nullable = false)
    private Boolean monitorApp = false;

    @Lob
    @Column(name = "monitorAppDesc")
    private String monitorAppDesc;

    @Lob
    @Column(name = "relatedSearches")
    private String relatedSearches;

    
    @ColumnDefault("0")
    @Column(name = "mmvDisclosure", nullable = false)
    private Boolean mmvDisclosure = false;

    @Size(max = 25)
    @Column(name = "fileNumber", length = 25)
    private String fileNumber;

    
    @ColumnDefault("0")
    @Column(name = "patentSearchCompl", nullable = false)
    private Boolean patentSearchCompl = false;

    
    @ColumnDefault("0")
    @Column(name = "patentFiling", nullable = false)
    private Boolean patentFiling = false;

    @Size(max = 255)
    @Column(name = "mmvCategoryDesc")
    private String mmvCategoryDesc;

    @Size(max = 255)
    @Column(name = "dlmpCategoryDesc")
    private String dlmpCategoryDesc;

    @JsonBackReference(value = "form-disposition")
    @OneToOne(mappedBy = "disposition")
    private Form form;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
