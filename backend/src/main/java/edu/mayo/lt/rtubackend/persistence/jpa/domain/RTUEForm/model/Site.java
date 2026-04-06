package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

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
@Accessors(chain = true)
@Entity
@Table(name = "Site", schema = "dbo")
public class Site {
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
    @Column(name = "active", nullable = false)
    private Boolean active = false;

    @Size(max = 100)
    @Column(name = "name", length = 100)
    private String name;

    
    @ColumnDefault("0")
    @Column(name = "divisionAndLaboratorySupport", nullable = false)
    private Boolean divisionAndLaboratorySupport = false;

    @Column(name = "siteOrder")
    private Integer siteOrder;

//    @OneToMany(mappedBy = "site")
//    private Set<Division> divisions = new LinkedHashSet<>();
//
//    @OneToMany(mappedBy = "site")
//    private Set<Person> people = new LinkedHashSet<>();


    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
