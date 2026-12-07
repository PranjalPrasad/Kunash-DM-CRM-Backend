package com.DM.CRM.config;

import com.DM.CRM.security.AuthUser;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/**
 * Fills createdAt, updatedAt, createdBy and updatedBy on every BaseEntity.
 * createdBy and updatedBy come from the signed-in user (empty for login, webhooks and scheduler jobs).
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class JpaAuditingConfig {

    @Bean
    public AuditorAware<Long> auditorAware() {
        return () -> {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.getPrincipal() instanceof AuthUser authUser) {
                return Optional.of(authUser.getUserId());
            }
            return Optional.empty();
        };
    }
}
