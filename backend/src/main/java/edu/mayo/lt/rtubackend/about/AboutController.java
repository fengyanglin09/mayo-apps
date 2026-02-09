package edu.mayo.lt.rtubackend.about;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/about")
@RequiredArgsConstructor
public class AboutController {

    private final AboutService aboutService;

    @GetMapping("/info")
    public ResponseEntity<AboutInfo> getAboutInfo() {
        return ResponseEntity.ok(aboutService.getAboutInfo());
    }
}
