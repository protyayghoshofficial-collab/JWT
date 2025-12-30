package com.jwt.rating_service.util;

import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;

public class JwtKeyProvider {
    private static final String SECRET =
            "MyJwtSecretCode5286#PerfectCodeForMe"; // >= 32 chars

    private JwtKeyProvider() {
        // prevent instantiation
    }

    public static Key getKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }
}
