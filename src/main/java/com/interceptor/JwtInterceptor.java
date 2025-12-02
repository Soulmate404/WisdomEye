package com.interceptor;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.HashMap;
import java.util.Map;

@Component
public class JwtInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行 OPTIONS 请求
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        // 获取请求头中的 token
        String token = request.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            System.out.println("jwt");
            return false;
        }
        DecodedJWT decodedJWT = JwtUtil.verifyToken(token);

        // 验证 token
        if (decodedJWT == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            System.out.println("jwt2");
            return false;
        }


        // 检查是否过期
        if (JwtUtil.isExpired(decodedJWT)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            System.out.println("jwt3");
            return false;
        }

        if (decodedJWT.getExpiresAt().getTime() < System.currentTimeMillis()-3600*1000) {
            Map<String,Object> claims = new HashMap<>();
            claims.put("is_admin", JwtUtil.isAdmin(decodedJWT));
            String newToken = JwtUtil.generateToken(claims);
            response.setHeader("Authorization",newToken );
        }



        return true;
    }
} 