package com.example.colegio.infra;

import com.example.colegio.service.AuthenticationService;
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
import java.util.Objects;

@Component
public class AuthenticationFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final AuthenticationService authenticationService;

    public AuthenticationFilter(TokenService tokenService,
                                AuthenticationService authenticationService) {
        this.tokenService = tokenService;
        this.authenticationService = authenticationService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)  throws ServletException, IOException {
        String token = getTokenFromRequest(request);

        if (!Objects.isNull(token)) {
            String subject = this.tokenService.getSubject(token);

            UserDetails details = this.authenticationService.loadUserByUsername(subject);
            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                    details,null, details.getAuthorities()
            );
            SecurityContextHolder.getContext().setAuthentication(authToken);
        }

        filterChain.doFilter(request, response);
    }

    private String getTokenFromRequest(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (!Objects.isNull(header)) {
            return header.replace("Bearer", "").trim();
        }
        return null;
    }
}
