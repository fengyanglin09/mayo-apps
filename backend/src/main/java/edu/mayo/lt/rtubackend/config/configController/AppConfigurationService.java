package edu.mayo.lt.rtubackend.config.configController;


import edu.mayo.lt.rtubackend.config.appProp.AppInfoProps;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppConfigurationService {

    private final AppInfoProps appInfoProps;

    public record AppConfiguration(
            String appName,
            String version,
            String environment,
            Boolean environmentRibbonVisible
    ) {}


    public AppConfiguration getAppConfiguration() {

        return new AppConfiguration(
                appInfoProps.appName(),
                appInfoProps.appVersion(),
                appInfoProps.appEnvironment(),
                !appInfoProps.appEnvironment().equalsIgnoreCase("PROD")
        );

    }


}
