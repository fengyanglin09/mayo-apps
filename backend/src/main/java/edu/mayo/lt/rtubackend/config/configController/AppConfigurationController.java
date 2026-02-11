package edu.mayo.lt.rtubackend.config.configController;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/app-configuration")
@RequiredArgsConstructor
public class AppConfigurationController {

    private final AppConfigurationService appConfigurationService;


    @GetMapping("/configurations")
    public ResponseEntity<AppConfigurationService.AppConfiguration> getConfiguration() {
        AppConfigurationService.AppConfiguration config = appConfigurationService.getAppConfiguration();
        return ResponseEntity.ok(config);
    }

}
