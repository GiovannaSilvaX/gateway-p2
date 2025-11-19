package org.example.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtService {
    @Value(
            "${login.jwt.secret}"
    )
    private byte[] secret;

    @Value(
            "${login.jwt.expiracao}"
    )
    private Long expiration;


    public String generateToken(UserDetails user) {
        Date date = new Date();
        SecretKey key = Keys.hmacShaKeyFor(secret);
        return Jwts.builder()
                .subject(user.getUsername())
                .issuedAt(date)
                .expiration(new Date(date.getTime() + expiration))
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }
}