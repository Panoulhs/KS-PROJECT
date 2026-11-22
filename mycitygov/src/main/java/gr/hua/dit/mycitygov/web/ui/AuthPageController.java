
package gr.hua.dit.mycitygov.web.ui;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class AuthPageController {

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {

        if (hasRole(authentication, "ROLE_ADMIN")) {
            return "redirect:/admin/dashboard";
        }

        if (hasRole(authentication, "ROLE_EMPLOYEE")) {
            return "redirect:/employee/dashboard";
        }

        if (hasRole(authentication, "ROLE_CITIZEN")) {
            return "redirect:/citizen/dashboard";
        }

        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Access denied"
        );
    }

    private boolean hasRole(Authentication auth, String role) {
        return auth.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals(role)
                );
    }
}
