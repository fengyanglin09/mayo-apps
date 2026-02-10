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
@Table(name = "App_Property", schema = "dbo")
public class AppProperty {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(max = 25)
    
    @Column(name = "name", nullable = false, length = 25)
    private String name;

    @Lob
    @Column(name = "\"value\"")
    private String value;


}
