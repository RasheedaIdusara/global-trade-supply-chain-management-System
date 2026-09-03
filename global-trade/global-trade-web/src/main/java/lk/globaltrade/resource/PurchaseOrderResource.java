package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.dto.CarrierResponseDTO;
import lk.globaltrade.dto.PurchaseOrderRequestDTO;
import lk.globaltrade.dto.PurchaseOrderResponseDTO;
import lk.globaltrade.entity.PurchaseOrder;
import lk.globaltrade.exception.CarrierNotFoundException;
import lk.globaltrade.exception.CarrierNotFoundExceptionMapper;
import lk.globaltrade.service.PurchaseOrderService;
import lk.globaltrade.service.ShipmentService;

import java.util.List;

@DeclareRoles({
        "ADMIN",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER"
})
@Path("/purchase-orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PurchaseOrderResource {

    @EJB
    private PurchaseOrderService purchaseOrderService;

    @EJB
    private ShipmentService  shipmentService;

    @GET
    @Path("/getcarriers")
    @RolesAllowed({
            "ADMIN",
            "LOGISTICS_COORDINATOR",
            "WAREHOUSE_MANAGER"
    })
    public Response getAllCarriers() {

        try {

            List<CarrierResponseDTO> carriers =
                    shipmentService.getAllCarriers();

            return Response
                    .ok(carriers)
                    .build();

        } catch (Exception e) {

            e.printStackTrace();

            return Response
                    .status(
                            Response.Status.INTERNAL_SERVER_ERROR
                    )
                    .entity(
                            new CarrierNotFoundExceptionMapper.ErrorResponse(
                                    "Faild to Load Carriers"
                            )
                    )
                    .build();
        }
    }


    @POST
    @Path("/create")
    @RolesAllowed({
            "ADMIN",
            "LOGISTICS_COORDINATOR",
            "WAREHOUSE_MANAGER"
    })
    public Response createPurchaseOrder(
            PurchaseOrderRequestDTO request
    ) {

        try {

            if (request == null) {

                return Response
                        .status(Response.Status.BAD_REQUEST)
                        .entity(
                                new SupplierResource.ErrorResponse(
                                        "Request body is required."
                                )
                        )
                        .build();
            }


            PurchaseOrder purchaseOrder =
                    purchaseOrderService.createPurchaseOrder(
                            request.getSupplierCode(),
                            request.getProductCode(),
                            request.getQuantity(),
                            request.getWarehouseCode(),
                            request.getCarrierId()
                    );


            // =========================================
            // CREATE RESPONSE DTO
            // =========================================

            PurchaseOrderResponseDTO responseDTO =
                    new PurchaseOrderResponseDTO(
                            purchaseOrder.getPurchaseOrderCode(),
                            purchaseOrder.getSupplier().getSupplierCode(),
                            purchaseOrder.getOrderDate(),
                            purchaseOrder.getStatus().name()
                    );


            // =========================================
            // RETURN RESPONSE
            // =========================================

            return Response
                    .status(Response.Status.CREATED)
                    .entity(responseDTO)
                    .build();


        } catch (IllegalArgumentException e) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(
                            new SupplierResource.ErrorResponse(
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
                            new SupplierResource.ErrorResponse(
                                    "Failed to create purchase order."
                            )
                    )
                    .build();
        }
    }

}
