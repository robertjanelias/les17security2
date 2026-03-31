package nl.novi.les17.les17security;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component("securityHelper")
public class SecurityHelper {
    public boolean hasAccess(Jwt jwt, String username) {
        return jwt.getClaimAsString("preferred_username").equals(username);
    }
}
