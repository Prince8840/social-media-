package com.connectsphere.security;

import com.connectsphere.entity.AuditLog;
import com.connectsphere.repository.AuditLogRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final AuditLogRepository auditLogRepository;

    public CustomAuthenticationSuccessHandler(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        String username = authentication.getName();
        String ipAddress = request.getRemoteAddr();

        // Audit Log entry
        AuditLog logEntry = AuditLog.builder()
                .username(username)
                .action("LOGIN_SUCCESS")
                .details("User logged in successfully")
                .ipAddress(ipAddress)
                .build();
        auditLogRepository.save(logEntry);

        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

        if (roles.contains("ROLE_ADMIN")) {
            response.sendRedirect("/admin/dashboard");
        } else {
            response.sendRedirect("/feed");
        }
    }
}
