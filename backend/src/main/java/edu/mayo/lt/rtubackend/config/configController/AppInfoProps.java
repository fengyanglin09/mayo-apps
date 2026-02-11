package edu.mayo.lt.rtubackend.config.configController;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.app-info")
public record AppInfoProps (
        String appName,
        String appVersion,
        String appEnvironment
){
}
