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
@Table(name = "Users", schema = "dbo")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roleid")
    private Role roleid;

    @Size(max = 30)
    @NotNull
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    @NotNull
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @NotNull
    @Column(name = "Active", nullable = false)
    private Boolean active = false;

    @Size(max = 10)
    @Column(name = "LANID", length = 10)
    private String lanid;

    @Size(max = 10)
    @Column(name = "RACFID", length = 10)
    private String racfid;

    @Size(max = 40)
    @Column(name = "FirstName", length = 40)
    private String firstName;

    @Size(max = 20)
    @Column(name = "MiddleName", length = 20)
    private String middleName;

    @Size(max = 40)
    @Column(name = "LastName", length = 40)
    private String lastName;

}
