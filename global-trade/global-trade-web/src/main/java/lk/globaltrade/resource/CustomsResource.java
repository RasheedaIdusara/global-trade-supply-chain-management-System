package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.dto.CustomsResponseDTO;
import lk.globaltrade.dto.ShipmentResponseDTO;
import lk.globaltrade.dto.ShipmentStatusRequestDTO;
import lk.globaltrade.entity.Customs;
import lk.globaltrade.entity.Shipment;
import lk.globaltrade.exception.CustomsExceptionsMapper;
import lk.globaltrade.service.CustomsService;

import java.util.List;

@DeclareRoles({
        "ADMIN",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER",
        "CUSTOMS_AGENT"
})
@Path("/customs")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomsResource {

    @EJB
    private CustomsService customsService;

    @GET
    @Path("/shipments")
    @RolesAllowed({
            "ADMIN",
            "CUSTOMS_AGENT"
    })
    public Response getCustomsShipments() {

        try {

            List<Shipment> shipments =
                    customsService.getCustomsShipments();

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
                    .status(
                            Response.Status.INTERNAL_SERVER_ERROR
                    )
                    .entity(
                            new CustomsExceptionsMapper.ErrorResponse(
                                    "Failed to load customs shipments."
                            )
                    )
                    .build();
        }
    }

    @POST
    @Path("/{shipmentCode}/add")
    @RolesAllowed({
            "ADMIN",
            "CUSTOMS_AGENT"
    })
    public Response addToCustoms(
            @PathParam("shipmentCode")
            String shipmentCode
    ) {

        try {

            if (shipmentCode == null ||
                    shipmentCode.isBlank()) {

                return Response
                        .status(Response.Status.BAD_REQUEST)
                        .entity(
                                new CustomsExceptionsMapper.ErrorResponse(
                                        "Shipment code is required."
                                )
                        )
                        .build();
            }


            customsService.addToCustoms(
                    shipmentCode
            );


            return Response
                    .status(Response.Status.CREATED)
                    .entity(
                            new MessageResponse(
                                    "Shipment added to customs successfully."
                            )
                    )
                    .build();

        } catch (IllegalArgumentException e) {

            return Response
                    .status(
                            Response.Status.BAD_REQUEST
                    )
                    .entity(
                            new CustomsExceptionsMapper.ErrorResponse(
                                    e.getMessage()
                            )
                    )
                    .build();

        } catch (Exception e) {

            e.printStackTrace();

            return Response
                    .status(
                            Response.Status.INTERNAL_SERVER_ERROR
                    )
                    .entity(
                            new CustomsExceptionsMapper.ErrorResponse(
                                    "Failed to add shipment to customs."
                            )
                    )
                    .build();
        }
    }

    @GET
    @Path("/all")
    @RolesAllowed({
            "ADMIN",
            "CUSTOMS_AGENT"
    })
    public Response getAllCustoms() {

        try {

            List<Customs> customsList =
                    customsService.getAllCustoms();


            List<CustomsResponseDTO> response =
                    customsList.stream()
                            .map(customs ->
                                    new CustomsResponseDTO(
                                            customs.getCustomsId(),
                                            customs.getShipment()
                                                    .getShipmentCode(),
                                            customs.getCustomsDocument(),
                                            customs.getDeclarationDate()
                                                    .toString(),
                                            customs.getCustomsStatus()
                                                    .name(),
                                            customs.getDutyAmount(),
                                            customs.getCustomDescription()
                                    )
                            )
                            .toList();


            return Response
                    .ok(response)
                    .build();

        } catch (Exception e) {

            e.printStackTrace();

            return Response
                    .status(
                            Response.Status.INTERNAL_SERVER_ERROR
                    )
                    .entity(
                            new CustomsExceptionsMapper.ErrorResponse(
                                    "Failed to load customs records."
                            )
                    )
                    .build();
        }
    }

    @PUT
    @Path("/{id}/status")
    @RolesAllowed({
            "ADMIN",
            "CUSTOMS_AGENT"
    })
    public Response updateCustomsStatus(
            @PathParam("id")
            Integer customsId,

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
                                new CustomsExceptionsMapper.ErrorResponse(
                                        "Customs status is required."
                                )
                        )
                        .build();
            }


            customsService.updateCustomsStatus(
                    customsId,
                    request.getStatus()
            );


            return Response
                    .ok(
                            new MessageResponse(
                                    "Customs status and shipment status and inventory updated successfully."
                            )
                    )
                    .build();


        } catch (IllegalArgumentException e) {

            return Response
                    .status(
                            Response.Status.BAD_REQUEST
                    )
                    .entity(
                            new CustomsExceptionsMapper.ErrorResponse(
                                    e.getMessage()
                            )
                    )
                    .build();

        } catch (Exception e) {

            e.printStackTrace();

            return Response
                    .status(
                            Response.Status.INTERNAL_SERVER_ERROR
                    )
                    .entity(
                            new CustomsExceptionsMapper.ErrorResponse(
                                    "Failed to update customs status."
                            )
                    )
                    .build();
        }
    }

    // =========================================
    // MESSAGE RESPONSE
    // =========================================

    public static class MessageResponse {

        private String message;

        public MessageResponse() {
        }

        public MessageResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
