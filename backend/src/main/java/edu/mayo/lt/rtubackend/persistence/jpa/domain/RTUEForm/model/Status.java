package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.experimental.Accessors;

@Getter
@Setter
@Entity
@Accessors(chain = true)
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


    @JsonManagedReference(value = "phase-status")
    @OneToMany(mappedBy = "status", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("updtTime DESC")
    private List<Phase> phases;


    public void addPhase(Phase phase) {
        if(phase == null) return;
        if(this.phases == null) this.phases = new ArrayList<>();

        phase.setStatus(this);
        this.phases.add(phase);
    }

    public boolean removePhaseById(Long phaseId){
        if (phaseId == null || this.phases == null || this.phases.isEmpty()) return false;

        return this.phases.removeIf(phase -> {
            if(phaseId.equals(phase.getId())){
                phase.setStatus(null);
                return true;
            }
            return false;
        });
    }


//    @Transient
    @JsonProperty("latestPhase")
    public Phase getLatestPhase() {
        System.out.println("getLatestPhase called, phases = " + (phases == null ? null : phases.size()));
        if (phases == null || phases.isEmpty()) return null;
        return phases.get(0); // first element is latest because of @OrderBy(... DESC)
    }

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
