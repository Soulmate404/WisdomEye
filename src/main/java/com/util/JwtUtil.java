package com.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

import java.util.Date;
import java.util.Map;

public class JwtUtil {
    private static final String SECRET_KEY = "your-secret-key"; // 密钥
    private static final long EXPIRE_TIME = 60 * 60 * 1000; // 过期时间：1小时

    // 生成 JWT
    public static String generateToken(Map<String, Object> claims) {
        var jwtBuilder = JWT.create();
        for (Map.Entry<String, Object> entry : claims.entrySet()) {
            jwtBuilder.withClaim(entry.getKey(), entry.getValue().toString());
        }
        Date date = new Date(System.currentTimeMillis() + EXPIRE_TIME);
        Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);
        return jwtBuilder.withExpiresAt(date).sign(algorithm);
    }

    // 验证 JWT
    public static DecodedJWT verifyToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);
            return JWT.require(algorithm).build().verify(token);
        } catch (Exception e) {
            return null;
        }
    }

    // 获取是否管理员
    public static boolean isAdmin(DecodedJWT jwt) {
        if (jwt == null) {
            return false;
        }
        return Boolean.parseBoolean(jwt.getClaim("is_admin").asString());
    }


    // 检查是否过期
    public static boolean isExpired(DecodedJWT jwt) {
        Date expiresAt = jwt.getExpiresAt();
        if (expiresAt == null) {
            return true;
        }
        return expiresAt.before(new Date());
    }
}
