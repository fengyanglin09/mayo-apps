package edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;


@JsonIgnoreProperties(ignoreUnknown = true)
public record UserEntityDto(Long id,
                            Integer version,
                            @NotNull String lanId,
                            String lastname,
                            String firstname,
                            String fullname,
                            @Email String emailAddress,
                            String department,
                            String jobTitle,
                            byte[] photo,
                            Set<UserRole> roles,
                            LocalDateTime accessDateTime) implements Serializable {
}
