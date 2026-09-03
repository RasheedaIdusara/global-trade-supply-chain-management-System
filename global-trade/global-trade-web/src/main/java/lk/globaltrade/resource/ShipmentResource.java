package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.dto.ShipmentResponseDTO;
import lk.globaltrade.dto.ShipmentStatusRequestDTO;
import lk.globaltrade.entity.Shipment;
import lk.globaltrade.exception.ShipmentNotFoundException;
import lk.globaltrade.exception.ShipmentNotFoundExceptionMapper;
import lk.globaltrade.service.ShipmentService;

import java.util.List;

@DeclareRoles({
        "ADMIN",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER"
})
@Path("/Shipments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ShipmentResource {

    @EJB
    private ShipmentService shipmentService;

    @GET
    @Path("/all")
    @RolesAllowed({
            "ADMIN",
            "LOGISTICS_COORDINATOR",
            "WAREHOUSE_MANAGER"
    })
    public Response getAllShipments() {

        try {

            List<Shipment> shipments =
                    shipmentService.getAllShipments();

            List<ShipmentResponseDTO> response =
                    shipments.stream()
                            .map(shipment ->
                                    new ShipmentResponseDTO(
                                            shipment.getShipmentCode(),
                                            shipment.getPurchaseOrder()
                                                    .getPurchaseOrderCode(),
                                            shipment.getWarehouse()
                                                    .getWarehouseCode(),
                                            shipment.getWarehouse()
                                                    .getWarehouseName(),
                                            shipment.getCarrier()
                                                    .getCarrierName(),
                                            shipment.getShipmentDate()
                                                    .toString(),
                                            shipment.getStatus().name()
                                    )
                            )
                            .toList();

            return Response
                    .ok(response)
                    .build();

        } catch (Exception e) {

            e.printStackTrace();

            return Response
                    .status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(
                            new SupplierResource.ErrorResponse(
                                    "Failed to load shipments."
                            )
                    )
                    .build();
        }
    }

    // =========================================
    // UPDATE SHIPMENT STATUS
    // =========================================

    @PUT
    @Path("/{code}/status")
    @RolesAllowed({
            "ADMIN",
            "LOGISTICS_COORDINATOR",
            "WAREHOUSE_MANAGER",
            "CUSTOMS_AGENT"
    })
    public Response updateShipmentStatus(
            @PathParam("code") String shipmentCode,
            ShipmentStatusRequestDTO request
    ) {

        try {

            if (request == null ||
                    request.getStatus() == null ||
                    request.getStatus().isBlank()) {

                return Response
                        .status(
                                Response.Status.BAD_REQUEST
                        )
                        .entity(
                                new ShipmentNotFoundExceptionMapper.ErrorResponse(
                                        "Shipment status is required."
                                )
                        )
                        .build();
            }


            shipmentService.updateShipmentStatus(
                    shipmentCode,
                    request.getStatus()
            );


            return Response
                    .ok(
                            new SupplierResource.MessageResponse(
                                    "Shipment status updated successfully."
                            )
                    )
                    .build();


        } catch (ShipmentNotFoundException e) {

            return Response
                    .status(
                            Response.Status.BAD_REQUEST
                    )
                    .entity(
                            new ShipmentNotFoundExceptionMapper.ErrorResponse(
                                    e.getMessage()
                            )
                    )
                    .build();
        }
    }

}
