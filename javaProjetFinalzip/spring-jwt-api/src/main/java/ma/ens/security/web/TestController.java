package ma.ens.security.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/user/profile")
    public Map<String, Object> userProfile(Authentication authentication) {
        return Map.of(
                "message", "Bienvenue dans l'espace USER",
                "username", authentication.getName(),
                "authorities", authentication.getAuthorities()
        );
    }

    @GetMapping("/admin/dashboard")
    public Map<String, Object> adminDashboard(Authentication authentication) {
        return Map.of(
                "message", "Bienvenue dans l'espace ADMIN",
                "username", authentication.getName(),
                "authorities", authentication.getAuthorities()
        );
    }
}