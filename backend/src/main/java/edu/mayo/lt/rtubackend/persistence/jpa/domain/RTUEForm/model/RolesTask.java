package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "RolesTasks", schema = "dbo")
public class RolesTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "taskid")
    private Task taskid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roleid")
    private Role roleid;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    
    @ColumnDefault("0")
    @Column(name = "CanCreate", nullable = false)
    private Boolean canCreate = false;

    
    @ColumnDefault("0")
    @Column(name = "CanRead", nullable = false)
    private Boolean canRead = false;

    
    @ColumnDefault("0")
    @Column(name = "CanUpdate", nullable = false)
    private Boolean canUpdate = false;

    
    @ColumnDefault("0")
    @Column(name = "CanDelete", nullable = false)
    private Boolean canDelete = false;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
