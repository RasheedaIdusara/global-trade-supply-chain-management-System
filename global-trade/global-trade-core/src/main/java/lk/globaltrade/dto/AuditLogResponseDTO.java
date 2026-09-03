package lk.globaltrade.dto;

public class AuditLogResponseDTO {


    private Long id;
    private String email;
    private String role;
    private String action;
    private String description;
    private String status;
    private String timestamp;

    public AuditLogResponseDTO() {
    }

    public AuditLogResponseDTO(
            Long id,
            String email,
            String role,
            String action,
            String description,
            String status,
            String timestamp
    ) {
        this.id = id;
        this.email = email;
        this.role = role;
        this.action = action;
        this.description = description;
        this.status = status;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getAction() {
        return action;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getTimestamp() {
        return timestamp;
    }

}
