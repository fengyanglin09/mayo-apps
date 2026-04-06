package edu.mayo.lt.rtubackend.integration.webClient.graphApi;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GraphUserDto(
        String city,
        String department,
        String displayName,
        String employeeId,
        String givenName,
        String id,
        String jobTitle,
        String mail,
        String mailNickname,
        String officeLocation,
        String onPremisesSecurityIdentifier,
        String state,
        String surname,
        List<String> businessPhones,
        String mobilePhone
) {

    @JsonProperty("preferredPhone")
    public String preferredPhone() {
        return businessPhones != null && !businessPhones.isEmpty()
                ? businessPhones.get(0)
                : mobilePhone;
    }
}
