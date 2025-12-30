package com.jwt.demo.jwt.utill;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    private final Key key;
    private final long expirationMs;

    public JwtUtil(@Value("${jwt.secret}") String sec,
                   @Value("${jwt.expiration-ms}") long expirationMs){
        this.key= Keys.hmacShaKeyFor(sec.getBytes());
        this.expirationMs=expirationMs;
    }

    public String generateToken(String username){
        Date now=new Date();
        Date expiry=new Date(now.getTime()+ expirationMs);
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(JwtKeyProvider.getKey(),SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid(String token){
        try{
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJwt(token);
            return true;
        }
        catch (JwtException e){
            return false;
        }
    }

    public String getUsername(String token){
        return Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJwt(token)
                .getBody()
                .getSubject();
    }
}
