package edu.mayo.lt.rtubackend.integration.webClient.graphApi;


import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/graph-users")
public class GraphUserController {

    private final GraphUserService graphUserService;

    @GetMapping("/lanid/{lanId}")
    public GraphUserDto getByLanId(Authentication authentication, @PathVariable String lanId) {
        return graphUserService.findByLanId(authentication, lanId);
    }

}
