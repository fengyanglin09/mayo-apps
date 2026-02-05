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
@Table(name = "Tasks", schema = "dbo")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 30)
    @NotNull
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @NotNull
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 25)
    @Column(name = "TaskCode", length = 25)
    private String taskCode;

    @Size(max = 255)
    @Column(name = "TaskDesc")
    private String taskDesc;

    @OneToMany(mappedBy = "taskid")
    private Set<RolesTask> rolesTasks = new LinkedHashSet<>();

}
