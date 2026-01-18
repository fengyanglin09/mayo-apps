package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model;

import java.util.Set;

public interface User {

    Long getId();

    Integer getVersion();

    String getLastname();

    String getFirstname();

    String getFullname();

    String getDisplayname();

    String getLanId();

    String getEmailAddress();

    String getDepartment();

    String getJobTitle();

    Set<UserRole> getRoles();
}
