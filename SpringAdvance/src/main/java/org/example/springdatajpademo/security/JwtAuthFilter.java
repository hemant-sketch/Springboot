package org.example.springdatajpademo.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.hibernate.grammars.hql.HqlParser;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
//import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        System.out.println("JWT FILTER INVOKED: " + request.getRequestURI());

        String header = request.getHeader("Authorization");
        if(header == null || !header.startsWith("Bearer ")){
            System.out.println("Authorization header missing or invalid");
            filterChain.doFilter(request, response);
            return;
        }

        try {
            String token  = header.substring(7);
            Claims claims  = jwtService.parseToken(token);
            String email = claims.getSubject();

            UserDetails user = userDetailsService.loadUserByUsername(email);

            UsernamePasswordAuthenticationToken auth  = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(auth);

            System.out.println("Email: " + user.getUsername());
            System.out.println("Role: " + user.getAuthorities());
            System.out.println("Authenticated: " + auth.isAuthenticated());
//            HqlParser.SecondContext
        } catch (Exception exception) {
            exception.printStackTrace();
    response.setStatus(HttpStatus.UNAUTHORIZED.value());
    return;
            }
        filterChain.doFilter(request, response);
        }
    }

