package com.DM.CRM.security;
import com.DM.CRM.entity.User;
import com.DM.CRM.enums.EntityStatus;
import com.DM.CRM.exception.UnauthorizedException;
import com.DM.CRM.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Reads the Bearer token and sets the signed-in user.
 * Not a @Component on purpose: SecurityConfig creates it, so it runs once inside the security chain.
 * A bad or missing token just means "not signed in"; protected URLs then answer 401.
 */
public class JwtAuthFilter extends OncePerRequestFilter {

    private static final String BEARER = "Bearer ";

    private final JwtService jwtService;
    private final UserRepository userRepository;

    public JwtAuthFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith(BEARER)) {
            String token = header.substring(BEARER.length()).trim();
            try {
                JwtPayload payload = jwtService.parseAccessToken(token);
                Optional<User> found = userRepository.findById(payload.userId());
                if (found.isPresent() && found.get().getStatus() == EntityStatus.ACTIVE) {
                    User user = found.get();
                    AuthUser authUser = new AuthUser(user.getId(), user.getEmail(), user.getRole(), user.getClientId());
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            authUser, null, List.of(new SimpleGrantedAuthority(user.getRole().getAuthority())));
                    SecurityContext context = SecurityContextHolder.createEmptyContext();
                    context.setAuthentication(authentication);
                    SecurityContextHolder.setContext(context);
                }
            } catch (UnauthorizedException e) {
                SecurityContextHolder.clearContext();
            }
        }
        chain.doFilter(request, response);
    }
}