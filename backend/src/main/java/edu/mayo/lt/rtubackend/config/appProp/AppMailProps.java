package edu.mayo.lt.rtubackend.config.appProp;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.mail-info")
public record AppMailProps(
        String from,
        String alertTo
)
{ }
