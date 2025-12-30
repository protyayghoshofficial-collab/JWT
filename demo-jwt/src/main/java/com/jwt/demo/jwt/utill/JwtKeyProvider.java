package com.jwt.demo.jwt.utill;


import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;

public final class JwtKeyProvider {

        // MUST be same in Gateway and Product Service
        private static final String SECRET =
                "MyJwtSecretCode5286#PerfectCodeForMe"; // >= 32 chars

        private JwtKeyProvider() {
            // prevent instantiation
        }

        public static Key getKey() {
            return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
        }
}
