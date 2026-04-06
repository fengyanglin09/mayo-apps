package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Getter
@Setter
@Entity
@Table(name = "Status", schema = "dbo")
public class Status {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "priorityId")
    private Priority priority;

    @Column(name = "userId")
    private Long userId;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Column(name = "finalDispDt")
    private Instant finalDispDt;

    @Column(name = "licensingCompletionDt")
    private Instant licensingCompletionDt;

    @Lob
    @Column(name = "notes")
    private String notes;

    @Column(name = "vfyTestImplDt")
    private Instant vfyTestImplDt;

    // In a one-to-one model each Status is owned by a single Form. This is the inverse side.
    @JsonBackReference(value = "form-status")
    @OneToOne(mappedBy = "status")
    private Form form;

    // Each Status is also linked one-to-one with a Phase (inverse side).
    // NOTE: To include Phase when serializing a Form -> Status -> Phase chain we
    // expose the `phase` field as the managed (serialized) side. Jackson's
    // @JsonManagedReference / @JsonBackReference pair prevents infinite recursion
    // while allowing one side to be serialized. Here we mark `phase` as the
    // managed side so it will appear in the JSON for Status. The corresponding
    // field in Phase (the owner) should be annotated with
    // @JsonBackReference(value = "phase-status").
    @JsonManagedReference(value = "phase-status")
    @OneToOne(mappedBy = "status", cascade = CascadeType.ALL, orphanRemoval = true)
    private Phase phase;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
