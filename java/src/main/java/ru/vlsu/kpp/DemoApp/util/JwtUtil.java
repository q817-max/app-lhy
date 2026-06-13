package ru.vlsu.kpp.DemoApp.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_TIME = 864_000_000; // 10 days

    public String generateToken(String subject) {
        return Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    public Boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    public String extractUsername(String token) {
        try {
            return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
        } catch (JwtException e) {
            throw new JwtException("Invalid token");
        }
    }

// 新的方法：从token中提取用户ID
public Integer extractUserId(String token) {
    try {
        String subject = extractUsername(token);
        if (subject.startsWith("USER_ID_")) {
            return Integer.parseInt(subject.substring(8));
        }
    } catch (Exception e) {
        // 忽略解析错误，返回null
    }
    return null;
}

// 新的方法：从token中提取管理员ID
public Integer extractAdminId(String token) {
    try {
        String subject = extractUsername(token);
        if (subject.startsWith("ADMIN_ID_")) {
            return Integer.parseInt(subject.substring(9));
        }
    } catch (Exception e) {
        // 忽略解析错误，返回null
    }
    return null;
}

}