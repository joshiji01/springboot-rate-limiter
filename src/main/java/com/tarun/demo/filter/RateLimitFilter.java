package com.tarun.demo.filter;

import com.tarun.demo.strategy.RateLimiterStrategy;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class RateLimitFilter extends HttpFilter {

    private final RateLimiterStrategy limiter;

    public RateLimitFilter(RateLimiterStrategy limiter) {
        this.limiter = limiter;
    }

    @Override
    protected void doFilter(HttpServletRequest request,
                            HttpServletResponse response,
                            FilterChain chain)
            throws IOException, ServletException {

        String ip = request.getRemoteAddr();

        if (!limiter.allowRequest(ip)) {
            response.setStatus(429);
            response.getWriter().write("Too Many Requests");
            return;
        }

        chain.doFilter(request, response);
    }
}