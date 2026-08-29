package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.service.SupplierPerformanceService;

@DeclareRoles({
        "ADMIN",
        "SUPPLIER_COORDINATOR",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER",
        "CUSTOMS_AGENT"
})
@Path("/supplier-performance")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SupplierPerformanceResource {

    @Inject
    private SupplierPerformanceService performanceService;

    @GET
    @Path("/all")
    @RolesAllowed({"ADMIN","SUPPLIER_COORDINATOR"})
    public Response getAllPerformance() {

        return Response
                .ok(performanceService.getAllPerformance())
                .build();
    }

}
