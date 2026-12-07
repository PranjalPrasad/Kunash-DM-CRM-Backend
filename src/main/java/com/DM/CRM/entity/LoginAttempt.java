package com.DM.CRM.entity;
import com.DM.CRM.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * One sign-in try (success or failure). Used for the security view and to spot attacks.
 * The time of the attempt is createdAt.
 */
@Entity
@Table(name = "login_attempts")
public class LoginAttempt extends BaseEntity {

    @Column(name = "email", nullable = false, length = 190)
    private String email;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "success", nullable = false)
    private boolean success;

    @Column(name = "failure_reason", length = 60)
    private String failureReason;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "user_agent", length = 255)
    private String userAgent;

    public LoginAttempt() {
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }
}
