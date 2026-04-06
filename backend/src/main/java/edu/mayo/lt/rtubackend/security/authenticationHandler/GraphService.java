package edu.mayo.lt.rtubackend.security.authenticationHandler;


import edu.mayo.it.security.appSecurityUser.AzureGraphApiUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Collections;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GraphService {

    private static final String GRAPH_BASE_URL = "https://graph.microsoft.com/v1.0";
    private static final String[] USER_FIELDS = new String[]{
            "city",
            "department",
            "displayName",
            "employeeId",
            "givenName",
            "id",
            "jobTitle",
            "mail",
            "mailNickname",
            "officeLocation",
            "onPremisesSecurityIdentifier",
            "state",
            "surname",
            "businessPhones",
    };

    private final ObjectMapper objectMapper;

    /**
     * Fetch extended user info from Microsoft Graph.
     */
    private Map<String, Object> getUserProfile(String accessToken) {
        try {
            String select = String.join(",", USER_FIELDS);
            String url = GRAPH_BASE_URL + "/me?$select=" + select;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + accessToken)
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return objectMapper.readValue(response.body(), new TypeReference<>() {});
            } else {
                System.err.println("Graph /me call failed: " + response.statusCode() + " - " + response.body());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Collections.emptyMap();
    }

    public AzureGraphApiUser getGraphUser(String accessToken) {
        Map<String, Object> profile = getUserProfile(accessToken);
        if (profile.isEmpty()) {
            return null;
        }
        AzureGraphApiUser user = AzureGraphApiUser.builder()
                .id(profile.get("id").toString())
                .lanId(profile.get("mailNickname").toString())
                .emailAddress(profile.get("mail").toString())
                .fullName(profile.get("displayName").toString())
                .firstName(profile.get("givenName").toString())
                .lastName(profile.get("surname").toString())
                .department((String) profile.get("department"))
                .jobTitle((String) profile.get("jobTitle"))
                .workSiteCity((String) profile.get("city"))
                .workSiteState((String) profile.get("state"))
                .mailLocation((String) profile.get("officeLocation"))
                .personId((String) profile.get("employeeId"))
                .systemId((String) profile.get("onPremisesSecurityIdentifier"))
                .build();

        return user;
    }

    /**
     * Fetch the user's profile photo (optional).
     * Returns a byte array, or null if none found.
     */
    public byte[] getUserPhoto(String accessToken) {
        try {
            String url = GRAPH_BASE_URL + "/me/photo/$value";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + accessToken)
                    .GET()
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<InputStream> response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());

            if (response.statusCode() == 200) {
                try (InputStream in = response.body();
                     ByteArrayOutputStream out = new ByteArrayOutputStream()) {
                    in.transferTo(out);
                    return out.toByteArray();
                }
            } else {
                System.out.println("No photo available or failed to fetch photo: " + response.statusCode());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
