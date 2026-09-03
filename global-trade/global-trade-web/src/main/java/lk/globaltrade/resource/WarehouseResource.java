package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.entity.Warehouse;
import lk.globaltrade.service.WarehouseService;

import java.util.List;

@DeclareRoles({
        "ADMIN",
        "SUPPLIER_COORDINATOR",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER",
        "CUSTOMS_AGENT"
})
@Path("/warehouses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class WarehouseResource {

    @EJB
    private WarehouseService warehouseService;

    @POST
    @Path("/register")
    @RolesAllowed({"ADMIN","WAREHOUSE_MANAGER"})
    public Response addWarehouse(Warehouse warehouse) {

        warehouseService.addWarehouse(warehouse);

        return Response
                .status(Response.Status.CREATED)
                .entity(warehouse)
                .build();
    }


    @GET
    @Path("/all")
    @RolesAllowed({"ADMIN","WAREHOUSE_MANAGER"})
    public Response getAllWarehouses() {

        List<Warehouse> warehouses =
                warehouseService.getAllWarehouses();

        return Response
                .ok(warehouses)
                .build();
    }


    @GET
    @Path("/{warehouseCode}")
    public Response getWarehouse(
            @PathParam("warehouseCode")
            String warehouseCode
    ) {

        Warehouse warehouse =
                warehouseService.getWarehouse(
                        warehouseCode
                );

        if (warehouse == null) {

            return Response
                    .status(Response.Status.NOT_FOUND)
                    .build();
        }

        return Response
                .ok(warehouse)
                .build();
    }

}
