package com.mdm.knowledge.api.components;

import java.util.Base64;
import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import com.mdm.knowledge.api.exceptions.UnauthorizedException;
import com.mdm.knowledge.api.model.AuthenticatedUser;
import com.mdm.knowledge.api.model.JwtUserClaims;
import com.mdm.knowledge.api.model.UserRole;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class JwtProvider {

    private final String issuer;
    private final long expirationMillis;
    private final SecretKey secretKey;

    public JwtProvider(String issuer, long expirationMillis, String secretBase64) {
        this.issuer = issuer;
        this.expirationMillis = expirationMillis;
        byte[] secretBytes = Base64.getDecoder().decode(secretBase64);
        this.secretKey = new SecretKeySpec(secretBytes, SignatureAlgorithm.HS256.getJcaName());
    }

    public String generateToken(AuthenticatedUser user) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationMillis);

        return Jwts.builder()
                .setClaims(Map.of(
                        "userId", user.userId(),
                        "email", user.email(),
                        "displayName", user.displayName(),
                        "organizationName", user.organizationName(),
                        "role", user.role().name(),
                        "authVersion", user.authVersion()))
                .setSubject(user.email())
                .setIssuer(issuer)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public JwtUserClaims validateAndParse(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .requireIssuer(issuer)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            return new JwtUserClaims(
                    claims.get("userId", String.class),
                    claims.get("email", String.class),
                    claims.get("displayName", String.class),
                    claims.get("organizationName", String.class),
                    UserRole.valueOf(claims.get("role", String.class)),
                    claims.get("authVersion", Integer.class));
        } catch (JwtException | IllegalArgumentException ex) {
            throw new UnauthorizedException();
        }
    }
}
