package nl.novi.les17.les17security;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello(@AuthenticationPrincipal Jwt jwt) {
        if (jwt != null) {
            return "Hello " + jwt.getClaimAsString("preferred_username");
        }
        else {
            return "Hello Stranger!";
        }
    }

    @GetMapping("/secret")
    public String tellSecret() {
        return "secret....";
    }

    @GetMapping("/users/{username}")
    @PreAuthorize("@securityHelper.hasAccess(authentication.principal, #username)")
    public String getSingleUser(@PathVariable String username, @AuthenticationPrincipal Jwt jwt) {
        return "Has acces!";
    }
}
