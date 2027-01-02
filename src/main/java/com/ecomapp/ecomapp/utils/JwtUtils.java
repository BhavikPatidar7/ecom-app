package com.ecomapp.ecomapp.utils;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;


@Component
public class JwtUtils {
    @Value("${jwt.secret_key}")
    private String SECRET_KEY;

    private Claims extractClaims(String token){
        return Jwts.parser().
                verifyWith(generateSecretKey()).
                build().
                parseSignedClaims(token).
                getPayload();
    }

    public String getUserName(String token){
        return extractClaims(token).getSubject();
    }

    private SecretKey generateSecretKey(){
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateToken(String userName){
        HashMap<String, Object> claims = new HashMap<>();
        return createToken(userName, claims);
    }

    private String createToken(String subject, HashMap<String, Object> claims){
        return Jwts.builder().
                claims(claims).
                subject(subject).
                header().empty().add("typ", "jwt").
                and().
                issuedAt(new Date(System.currentTimeMillis())).
                expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 60)).
                signWith(generateSecretKey()).
                compact();
    }

    private boolean isExpired(String token){
        return extractClaims(token).getExpiration().before(new Date());
    }
    public boolean isValidate(String token){
        return !isExpired(token);
    }
}
