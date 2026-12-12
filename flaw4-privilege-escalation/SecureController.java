
package security_demo.flaw4;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/secure/admin/dashboard/users")
public class SecureController {

    @PostMapping("/role-update")
    public String updateUserRole(
            @RequestParam String username,
            @RequestParam String newRole) {

        return "User " + username
                + " role successfully changed to "
                + newRole;
    }
}
