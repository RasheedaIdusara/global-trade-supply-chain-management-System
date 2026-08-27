package lk.globaltrade.context;

import jakarta.enterprise.context.RequestScoped;

@RequestScoped
public class AuditContext {

    private String description;

    private String action;

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void clear() {
        action = null;
        description = null;
    }

}
