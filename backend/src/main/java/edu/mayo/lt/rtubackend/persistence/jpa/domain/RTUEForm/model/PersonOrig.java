package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "PersonOrig", schema = "dbo")
public class PersonOrig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formOrigId")
    private FormOrig formOrig;

    @Size(max = 30)
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 35)
    @Column(name = "type", length = 35)
    private String type;

    @Size(max = 10)
    @Column(name = "lanId", length = 10)
    private String lanId;

    @Size(max = 100)
    @Column(name = "name", length = 100)
    private String name;

    @Size(max = 50)
    @Column(name = "phone", length = 50)
    private String phone;

    @Size(max = 100)
    @Column(name = "email", length = 100)
    private String email;

    @Size(max = 100)
    @Column(name = "laboratory", length = 100)
    private String laboratory;

    @Size(max = 100)
    @Column(name = "division", length = 100)
    private String division;

    @Size(max = 50)
    @Column(name = "otherType", length = 50)
    private String otherType;

    @Size(max = 100)
    @Column(name = "otherSite", length = 100)
    private String otherSite;

    @Size(max = 100)
    @Column(name = "site", length = 100)
    private String site;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
