package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Accessors(chain = true)
@Entity
@Table(name = "Person", schema = "dbo")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formid")
    private Form form;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "laboratoryId")
    private Laboratory laboratory;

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

    @ColumnDefault("1")
    @Column(name = "active", nullable = false)
    private Boolean active = false;

    @Size(max = 50)
    @Column(name = "otherType", length = 50)
    private String otherType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "siteId")
    private Site site;

    @Size(max = 100)
    @Column(name = "otherSite", length = 100)
    private String otherSite;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
