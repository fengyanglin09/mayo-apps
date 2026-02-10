package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model;


import edu.mayo.it.security.appSecurityUser.AzureGraphApiUser;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A user of the application.  Define what their roles are and who they are.
 */
@Entity
@Table( name = "app_user",
        uniqueConstraints = @UniqueConstraint(name = "unique_user_lanid", columnNames = "lanId")
)
@Accessors(chain = true)
@Getter
@Setter
public class UserEntity implements User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer version = 0;

    @NotNull
    @Column(name = "lan_id", nullable = false, unique = true)
    private String lanId;

    @Column(name = "last_name")
    private String lastname;
    @Column(name = "first_name")
    private String firstname;
    @Column(name = "full_name")
    private String fullname;

    @Email
    @Column(name = "email_address")
    private String emailAddress;
    private String department;

    @Column(name = "job_title")
    private String jobTitle;

//    @Lob
//    @LazyGroup("lobs")
    @Basic(fetch = FetchType.LAZY)
    private byte[] photo;

    @ElementCollection(targetClass = UserRole.class, fetch = FetchType.LAZY)
    @CollectionTable(
//            schema = "dbo",
            name = "app_user_role",
            joinColumns = @JoinColumn(name = "app_user_id", referencedColumnName = "id"),
            uniqueConstraints = {@UniqueConstraint(name = "unique_userrole", columnNames = {"app_user_id", "role"})})
    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private Set<UserRole> roles = new HashSet<>();


    @Column(name = "access_date_time", nullable = false)
    private Instant accessDateTime = Instant.now();

    public UserEntity() {
    }

    public UserEntity(String lanId, String lastname, String firstname) {
        Objects.requireNonNull(lanId);
        Objects.requireNonNull(lastname);
        Objects.requireNonNull(firstname);

        this.lanId = lanId;
        this.lastname = lastname;
        this.firstname = firstname;
        this.fullname = lastname + ", " + firstname;
    }

    public UserEntity(AzureGraphApiUser user) {
        Objects.requireNonNull(user);
        this.lanId = user.getLanId();
        this.lastname = user.getLastName();
        this.firstname = user.getFirstName();
        this.fullname = user.getFullName();
        this.emailAddress = user.getEmailAddress();
        this.department = user.getDepartment();
        this.jobTitle = user.getJobTitle();
        // photo and roles can be set separately if needed
    }


    /**
     *
     * should not be used for configuring the changed roles, this will still have the original roles
     * */
    public boolean hasAnyRole(UserRole... roles) {

        for (UserRole role : roles) {
            if(this.roles.contains(role)){
                return true;
            }
        }
        return false;
    }

    @Override
    public String getDisplayname() {
        if (lanId == null) {
            return getFullname();
        } else {
            return String.format("%s (%s)", getFullname(), lanId);
        }
    }

    @Override
    public String toString() {
        return "UserEntity{id=" + id +
                ", lanId=" + lanId +
                ", lastname=" + lastname +
                ", firstname=" + firstname +
                ", fullname=" + fullname +
                ", emailAddress=" + emailAddress +
                ", department=" + department +
                ", jobTitle=" + jobTitle +
                '}';
    }
}
