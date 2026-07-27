package com.tarun.demo.filter;

import com.tarun.demo.strategy.RedisFixedWindowLimiter;
import com.tarun.demo.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class RateLimitFilter extends HttpFilter {

    private final JwtService jwtService;
    private final RedisFixedWindowLimiter limiter;

    public RateLimitFilter(RedisFixedWindowLimiter limiter,
                           JwtService jwtService) {
        this.limiter = limiter;
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilter(HttpServletRequest request,
                            HttpServletResponse response,
                            FilterChain chain)
            throws IOException, ServletException {

        String key = request.getRemoteAddr();

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            if (jwtService.validate(token)) {
                key = jwtService.extractUsername(token);
            }
        }

        if (!limiter.allowRequest(key)) {
            response.setStatus(429);
            response.getWriter().write("Too Many Requests");
            return;
        }

        chain.doFilter(request, response);
    }
}