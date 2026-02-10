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

    @OneToMany(mappedBy = "status")
    private Set<Form> forms = new LinkedHashSet<>();

    @OneToMany
    private Set<Phase> phases = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
