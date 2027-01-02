package com.example.todo_backend.utility;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.JwtException;

import java.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Runs in front of todo endpoints and verify that the user has a valid JWT token 
@Component
public class AuthFilter extends OncePerRequestFilter {
    private final JwtService jwtService;

    @Autowired
    public AuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    // Should the request be filtered?
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return !request.getRequestURI().startsWith("/api/todos") ||
                request.getMethod().equals("OPTIONS"); // Allow preflight requests to pass through
    }

    // Filter the request and check for a valid JWT token
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) 
    throws ServletException, IOException {

        // Strip the value of the Authorization header to get the token and validate it
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(401);
            return;
        }

        // Validate information from the token
        Long userId;
        try {
            userId = jwtService.readUserID(authHeader.substring(7));
        } catch (JwtException | IllegalArgumentException e) {
            response.setStatus(401);
            return;
        }

        // Set the userId as an attribute in the request so that it can be accessed in the controller
        request.setAttribute("userId", userId);

        // passes down to controllers downstream
        filterChain.doFilter(request, response);
    }

}
