
package security_demo.flaw4;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/dashboard/users")
public class VulnerableController {

    @PostMapping("/role-update")
    public String updateUserRole(
            @RequestParam String username,
            @RequestParam String newRole) {

        // VULNERABILITY:
        // No server-side authorization check.
        // Any user can attempt to change a role.

        return "User " + username
                + " role successfully changed to "
                + newRole;
    }
}
