package com.example.projectmanagement.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.security.SecurityException;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    @Value("${app.jwt.secret}")
    private String secretKey;

    @Value("${app.jwt.expiration-milliseconds}")
    private long tokenValidityInMillis;

    private Key signingKey() {
        byte[] decodedKey = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(decodedKey);
    }


    public String generateToken(Authentication authentication) {

        String subject = authentication.getName();
        Date issuedAt = new Date();
        Date expiryAt = new Date(issuedAt.getTime() + tokenValidityInMillis);

        return Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(issuedAt)
                .setExpiration(expiryAt)
                .signWith(signingKey())
                .compact();
    }


    public String extractUsername(String token) {

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(signingKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }


    public boolean isTokenValid(String token) {

        try {
            Jwts.parserBuilder()
                    .setSigningKey(signingKey())
                    .build()
                    .parseClaimsJws(token);
            return true;

        } catch (SecurityException ex) {
            System.out.println("JWT signature validation failed");
        }catch (MalformedJwtException ex) {
            System.out.println("JWT structure is invalid");
        } catch (ExpiredJwtException ex) {
            System.out.println("JWT has expired");
        } catch (UnsupportedJwtException ex) {
            System.out.println("JWT type is unsupported");
        } catch (IllegalArgumentException ex) {
            System.out.println("JWT token is empty or null");
        }

        return false;
    }
}
