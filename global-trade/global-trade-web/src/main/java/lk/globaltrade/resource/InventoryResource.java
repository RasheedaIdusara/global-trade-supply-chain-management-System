package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.dto.InventoryResponseDTO;
import lk.globaltrade.entity.Inventory;
import lk.globaltrade.service.InventoryService;

import java.util.List;

@DeclareRoles({
        "ADMIN",
        "SUPPLIER_COORDINATOR",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER",
        "CUSTOMS_AGENT"
})
@Path("/inventory")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InventoryResource {

    @EJB
    InventoryService inventoryService;

    @GET
    @Path("/warehouse/{warehouseCode}")
    @RolesAllowed({"ADMIN","WAREHOUSE_MANAGER"})
    public Response getInventoryByWarehouse(
            @PathParam("warehouseCode") String warehouseCode) {

        try {

            List<InventoryResponseDTO> inventory =
                    inventoryService.getInventoryByWarehouse(
                            warehouseCode
                    );

            return Response.ok(inventory).build();

        } catch (Exception e) {

            e.printStackTrace();

            return Response
                    .status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Unable to load warehouse inventory")
                    .build();
        }
    }

}
