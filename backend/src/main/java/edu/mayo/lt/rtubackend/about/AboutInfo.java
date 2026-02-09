package edu.mayo.lt.rtubackend.about;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AboutInfo {

    private String dbUser;
    private String dbName;
    private String dbServer;
    private String dbVersion;
    private String appServer;
    private String appBuildNumber;
}
