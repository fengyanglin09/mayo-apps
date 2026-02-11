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
@Table(name = "RTUQuestion", schema = "dbo")
public class RTUQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 100)
    
    @Column(name = "code", nullable = false, length = 100)
    private String code;

    @Size(max = 100)
    @Column(name = "\"section\"", length = 100)
    private String section;

    @Column(name = "questionOrder")
    private Integer questionOrder;

    @Size(max = 1000)
    
    @Column(name = "question", nullable = false, length = 1000)
    private String question;

    @Size(max = 1000)
    
    @Column(name = "quesType", nullable = false, length = 1000)
    private String quesType;

    @Size(max = 1000)
    @Column(name = "typeContent", length = 1000)
    private String typeContent;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    
    @ColumnDefault("1")
    @Column(name = "active", nullable = false)
    private Boolean active = false;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
