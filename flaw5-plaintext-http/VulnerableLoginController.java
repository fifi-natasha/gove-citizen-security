
package security_demo.flaw5;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;

@RestController
public class VulnerableLoginController {

    @PostMapping(
        value = "/login",
        consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE
    )
    public String login(
            @RequestParam String username,
            @RequestParam String password) {

        // VULNERABILITY: Credentials are sent over plain HTTP
        return "Login request received for user: " + username;
    }
}
