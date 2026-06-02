package com.learningjourney.mahi.config;

import com.learningjourney.mahi.service.CustomUserDetailsService;
import com.learningjourney.mahi.service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class JWTAuthFilter extends OncePerRequestFilter {

    private JWTService jwtService;
    private CustomUserDetailsService customUserDetailsService;

    public JWTAuthFilter(
            JWTService jwtService,
            CustomUserDetailsService customUserDetailsService) {

        this.jwtService = jwtService;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if(header == null || !header.startsWith("Bearer ")){

            filterChain.doFilter(request,response);
            return;
        }

        String token = header.substring(7);

        String userName = jwtService.extractUserName(token);

        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(userName);

        if(jwtService.validateToken(token,userDetails.getUsername())){

            UsernamePasswordAuthenticationToken
                    usernamePasswordAuthenticationToken =
                    new UsernamePasswordAuthenticationToken(
                            userDetails,
                            null,
                            userDetails.getAuthorities()
                    );

            SecurityContextHolder.getContext()
                    .setAuthentication(
                            usernamePasswordAuthenticationToken
                    );
        }

        filterChain.doFilter(request,response);
    }
}


