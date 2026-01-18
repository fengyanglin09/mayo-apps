package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.dto;

import edu.mayo.it.security.appSecurityUser.AppSecurityUser;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;


@Getter
@Setter
@Accessors(chain = true)
public class UserDto implements Serializable {

    private String id;
    private String lanId;
    private String personId;
    private String firstName;
    private String lastName;
    private String email;
    private String fullName;
    private String jobTitle;
    private String department;
    private List<String> roles;
    private byte[] photo;

    public UserDto(AppSecurityUser user){
        this.id = user.getId();
        this.lanId = user.getLanId();
        this.personId = user.getPersonId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.email = user.getEmailAddress();
        this.fullName = user.getFullName();
        this.jobTitle = user.getJobTitle();
        this.department = user.getDepartment();
        this.roles = user.getRoles();
        this.photo = user.getPhoto();

    }

}
