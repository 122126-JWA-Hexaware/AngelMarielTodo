package com.example.todo_backend.utility;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.sql.Date;
import java.time.Duration;
import java.time.Instant;

@Service // Create bean of this class
public class JwtService {
    private final SecretKey key;

    // grab key from properties
    public JwtService(@Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); // take key and make it the secret key
    }

    public String createToken(Long userID) {
        return Jwts.builder()
                .subject(String.valueOf(userID)) // subject value is userID
                .expiration(Date.from(Instant.now().plus(Duration.ofHours(8)))) // expiration is +8 hrs from now
                .signWith(key) // sign with secret key
                .compact(); // turn into string
    }

    // read userID from JWT
    public Long readUserID(String token) {
        String subject = Jwts.parser().verifyWith(key).build() // build parser with secret key
                            .parseSignedClaims(token).getPayload().getSubject();
        return Long.valueOf(subject);
    }
}
