package lk.globaltrade.entity;

import jakarta.persistence.*;
import lk.globaltrade.enums.AuditStatus;

import java.time.Instant;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String role;

    private String action;

    @Enumerated(EnumType.STRING)
    private AuditStatus status;

    private Instant timestamp;

    @Column(length = 200)
    private String description;

    public AuditLog(String email, String role, String action,String description,AuditStatus status) {
        this.email = email;
        this.role = role;
        this.action = action;
        this.description = description;
        this.status = status;
        this.timestamp = Instant.now();
    }

    public AuditLog() {}



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getAction() {
        return action;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public AuditStatus getStatus() {
        return status;
    }

    public void setStatus(AuditStatus status) {
        this.status = status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
