package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.dto;

import edu.mayo.it.security.appSecurityUser.AppSecurityUser;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserRole;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;


@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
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

    public static UserDto fromEntity(UserEntity user) {
        if (user == null) return null;
        UserDto dto = new UserDto();
        dto.setId(user.getId() != null ? user.getId().toString() : null)
                .setLanId(user.getLanId())
                .setPersonId(null)
                .setFirstName(user.getFirstname())
                .setLastName(user.getLastname())
                .setEmail(user.getEmailAddress())
                .setFullName(user.getFullname())
                .setJobTitle(user.getJobTitle())
                .setDepartment(user.getDepartment())
                .setPhoto(user.getPhoto());

        if (user.getRoles() != null) {
            dto.setRoles(user.getRoles().stream().map(UserRole::getName).toList());
        }
        return dto;
    }

}
