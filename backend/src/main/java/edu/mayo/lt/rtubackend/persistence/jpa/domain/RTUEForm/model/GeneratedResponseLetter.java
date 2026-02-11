package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "generatedResponseLetter", schema = "dbo")
public class GeneratedResponseLetter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formId")
    private Form form;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responseLetterId")
    private ResponseLetter responseLetter;

    @Lob
    @Column(name = "letterText")
    private String letterText;

    @Size(max = 30)
    @Column(name = "updt_user", length = 30)
    private String updtUser;

    @Column(name = "updt_time")
    private Instant updtTime;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
