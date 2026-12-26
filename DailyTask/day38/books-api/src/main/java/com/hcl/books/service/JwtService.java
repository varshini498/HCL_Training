package com.hcl.books.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.access-expiration}")
    private long accessExpiration;

    @Value("${jwt.refresh-expiration}")
    private long refreshExpiration;

    private final Map<String, Long> revokedTokens =
            new ConcurrentHashMap<>();

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret));
    }

    public String generateAccessToken(String username) {
        return generateToken(
                username, "access", accessExpiration);
    }

    public String generateRefreshToken(String username) {
        return generateToken(
                username, "refresh", refreshExpiration);
    }

    private String generateToken(
            String username, String type, long expiration) {

        long now = System.currentTimeMillis();

        return Jwts.builder()
                .id(UUID.randomUUID().toString())
                .subject(username)
                .claim("type", type)
                .issuedAt(new Date(now))
                .expiration(new Date(now + expiration))
                .signWith(getSigningKey())
                .compact();
    }

    public Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, String type) {

        try {
            Claims claims = extractClaims(token);

            revokedTokens.entrySet().removeIf(entry ->
                    entry.getValue() <= System.currentTimeMillis());

            return type.equals(claims.get("type", String.class))
                    && claims.getExpiration().after(new Date())
                    && !revokedTokens.containsKey(claims.getId());

        } catch (Exception e) {
            return false;
        }
    }

    public void revokeToken(String token) {
        Claims claims = extractClaims(token);

        revokedTokens.put(
                claims.getId(),
                claims.getExpiration().getTime()
        );
    }
}