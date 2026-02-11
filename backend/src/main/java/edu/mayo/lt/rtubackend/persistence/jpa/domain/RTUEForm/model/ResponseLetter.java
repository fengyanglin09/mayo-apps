package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "ResponseLetter", schema = "dbo")
public class ResponseLetter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 255)
    @Column(name = "name")
    private String name;

    @Size(max = 100)
    @Column(name = "template", length = 100)
    private String template;

    
    @ColumnDefault("0")
    @Column(name = "active", nullable = false)
    private Boolean active = false;

    @Lob
    @Column(name = "templateTxt")
    private String templateTxt;

    @OneToMany(mappedBy = "responseLetter")
    private Set<GeneratedResponseLetter> generatedResponseLetters = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
