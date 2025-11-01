package org.epstesige.security;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Instant;
import java.util.Set;

@ApplicationScoped
public class JwtService {
    public String generateToken(String subject, Set<String> roles, String issuer, long expiresInSeconds) {
        Instant now = Instant.now();
        return Jwt.issuer(issuer)
                .subject(subject)
                .groups(roles)
                .issuedAt(now)
                .expiresAt(now.plusSeconds(expiresInSeconds))
                .sign();
    }
}
