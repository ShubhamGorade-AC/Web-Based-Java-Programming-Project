package com.sbproject.safejourney.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.Userrepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private Userrepository userRepo;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                   HttpServletResponse response,
                                   FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        // ✅ Skip auth endpoints
        if (path.startsWith("/api/auth")) {
            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("Authorization");

        // ✅ If no token → continue
        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(7);

        try {
            String email = jwtUtil.extractEmail(token);

            Optional<User> userOptional = userRepo.findByEmail(email);

            if (userOptional.isPresent()) {
            	UsernamePasswordAuthenticationToken auth =
            	        new UsernamePasswordAuthenticationToken(
            	                email,
            	                null,
            	                java.util.Collections.emptyList()
            	        );

            	auth.setDetails(new org.springframework.security.web.authentication
            	        .WebAuthenticationDetailsSource()
            	        .buildDetails(request));

            	SecurityContextHolder.getContext().setAuthentication(auth);
            }

        } catch (Exception e) {
            System.out.println("JWT Error ignored: " + e.getMessage());
        }

        filterChain.doFilter(request, response);
    }
}