package com.nt.jwtutil;


import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {
	private static final SecretKey key = Keys.hmacShaKeyFor("StateBankIndiaSecretKey1234567890".getBytes());

	// ✅ Generate Token for given customer
	public static String generateToken(String username) {
		return Jwts.builder().setSubject(username).setIssuer("StateBankServer").setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 5)) // 5 min valid
				.signWith(key).compact();
	}

    // ✅ Validate Token
    public static boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    // ✅ Extract Username
    public static String extractUsername(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }
}

