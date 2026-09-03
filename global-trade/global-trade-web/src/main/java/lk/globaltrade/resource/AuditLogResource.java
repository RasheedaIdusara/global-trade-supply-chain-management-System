package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.dto.AuditLogResponseDTO;
import lk.globaltrade.service.AuditLogService;

import java.util.List;

@Path("/audit-logs")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@DeclareRoles({
        "ADMIN",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER",
        "CUSTOMS_AGENT"
})
public class AuditLogResource {

    @EJB
    private AuditLogService auditLogService;


    // =========================================
    // RECENT AUDIT LOGS
    // =========================================

    @GET
    @Path("/recent")
    @RolesAllowed("ADMIN")
    public Response getRecentLogs(
            @QueryParam("limit")
            @DefaultValue("5")
            int limit
    ) {

        List<AuditLogResponseDTO> logs =
                auditLogService.getRecentLogs(limit);

        return Response
                .ok(logs)
                .build();
    }


    // =========================================
    // ALL AUDIT LOGS
    // =========================================

    @GET
    @Path("/all")
    @RolesAllowed("ADMIN")
    public Response getAllLogs() {

        return Response
                .ok(
                        auditLogService.getAllLogs()
                )
                .build();
    }

}
