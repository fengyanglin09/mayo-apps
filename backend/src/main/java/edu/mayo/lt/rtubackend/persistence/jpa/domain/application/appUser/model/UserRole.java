package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;

@JsonFormat(shape = JsonFormat.Shape.OBJECT)
@Getter
public enum UserRole {
    IT_ADMIN(UserRole.ROLE_PREFIX + "IT_ADMIN", "IT_ADMIN" , "IT Administrator", "Manage application configuration"),
    NAMESPACE_ADMIN(UserRole.ROLE_PREFIX + "NAMESPACE_ADMIN", "NAMESPACE_ADMIN", "Namespace Administrator", "Manage metric and threshold configuration"),
    TECHNICIAN(UserRole.ROLE_PREFIX + "TECHNICIAN", "TECHNICIAN", "Technician", ""),
    SPECIALIST(UserRole.ROLE_PREFIX + "SPECIALIST", "SPECIALIST", "Specialist", ""),
    CONSULTANT(UserRole.ROLE_PREFIX + "CONSULTANT", "CONSULTANT", "Consultant", ""),
    ADMINISTRATOR(UserRole.ROLE_PREFIX + "ADMINISTRATOR", "ADMINISTRATOR", "Administrator", ""),
    EDITOR(UserRole.ROLE_PREFIX + "EDITOR", "EDITOR", "editor", ""),
    USER(UserRole.ROLE_PREFIX + "USER", "USER", "user", ""),
    ADMIN(UserRole.ROLE_PREFIX + "ADMIN", "ADMIN", "admin", ""),
    TECH(UserRole.ROLE_PREFIX + "TECH", "TECH", "Technician", ""),
    SYSADMIN(UserRole.ROLE_PREFIX + "SYSADMIN", "SYSADMIN", "system admin", "rtu user"),
    IT_SUPPORT(UserRole.ROLE_PREFIX + "IT_SUPPORT", "IT_SUPPORT", "it support", "rtu user"),
    LIAISON(UserRole.ROLE_PREFIX + "LIAISON", "LIAISON", "liaison", "rtu user"),
    READ_ONLY(UserRole.ROLE_PREFIX + "READ_ONLY", "READ_ONLY", "read only", "rtu user"),
    REGULATORY_USER(UserRole.ROLE_PREFIX + "REGULATORY_USER", "regulatory user", "Technician", "rtu user");


    public static final String ROLE_PREFIX = "ROLE_";
    public static final String AUTHORIZED_SECURITY_ROLE = ROLE_PREFIX + "AUTHORIZED";
    public static final String UNAUTHORIZED_SECURITY_ROLE = ROLE_PREFIX + "UNAUTHORIZED";

    private final String securityRole;
    private final String authority;
    private final String friendlyName;
    private final String description;

    public static UserRole getRole(String roleName) {
        if(roleName != null) {
            if(roleName.startsWith(ROLE_PREFIX)) {
                roleName = roleName.substring(ROLE_PREFIX.length());
            }
            return UserRole.valueOf(roleName);
        }
        return null;
    }

    UserRole(String securityRole, String authority, String friendlyName, String description) {
        this.securityRole = securityRole;
        this.authority = authority;
        this.friendlyName = friendlyName;
        this.description = description;
    }

    public String getName() {
        return name();
    }

    @Override
    public String toString() {
        return getFriendlyName();
    }
}
