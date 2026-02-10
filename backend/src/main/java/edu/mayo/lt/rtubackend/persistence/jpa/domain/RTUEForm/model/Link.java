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
@Table(name = "Link", schema = "dbo")
public class Link {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formid")
    private Form form;

    @Size(max = 30)
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 15)
    @Column(name = "type", length = 15)
    private String type;

    @Size(max = 255)
    @Column(name = "link")
    private String link;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }
}
