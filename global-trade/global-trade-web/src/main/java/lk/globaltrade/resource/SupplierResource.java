package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.dto.SupplierRegisterRequestDTO;
import lk.globaltrade.dto.SupplierStatusRequestDTO;
import lk.globaltrade.entity.Supplier;
import lk.globaltrade.service.SupplierService;

@DeclareRoles({
        "ADMIN",
        "SUPPLIER_COORDINATOR",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER",
        "CUSTOMS_AGENT"
})
@Path("/suppliers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SupplierResource {

    @Inject
    private SupplierService supplierService;


    // REGISTER SUPPLIER
    @POST
    @Path("/register")
    @RolesAllowed({"ADMIN","SUPPLIER_COORDINATOR"})
    public Response registerSupplier(
            SupplierRegisterRequestDTO request) {

        try {

            Supplier supplier =
                    supplierService.registerSupplier(
                            request.getCompanyName(),
                            request.getEmail(),
                            request.getContact(),
                            request.getCountryId()
                    );

            return Response
                    .status(Response.Status.CREATED)
                    .entity(supplier)
                    .build();

        } catch (IllegalArgumentException e) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(
                            new ErrorResponse(e.getMessage())
                    )
                    .build();
        }
    }


    // =========================================
    // GET ALL SUPPLIERS
    // =========================================

    @GET
    @Path("/getsuppliers")
    @RolesAllowed({"ADMIN","SUPPLIER_COORDINATOR","WAREHOUSE_MANAGER"})
    public Response getAllSuppliers() {

        return Response
                .ok(supplierService.getAllSuppliers())
                .build();
    }


    // =========================================
    // GET SUPPLIER BY CODE
    // =========================================

    @GET
    @Path("/{code}")
    @RolesAllowed({"ADMIN","SUPPLIER_COORDINATOR"})
    public Response getSupplierByCode(
            @PathParam("code") String supplierCode) {

        Supplier supplier =
                supplierService.getSupplierByCode(
                        supplierCode
                );

        if (supplier == null) {

            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(
                            new ErrorResponse(
                                    "Supplier not found."
                            )
                    )
                    .build();
        }

        return Response
                .ok(supplier)
                .build();
    }


    // =========================================
    // UPDATE SUPPLIER STATUS
    // =========================================

    @PUT
    @Path("/{code}/status")
    @RolesAllowed({"ADMIN","SUPPLIER_COORDINATOR"})
    public Response updateSupplierStatus(
            @PathParam("code") String supplierCode,
            SupplierStatusRequestDTO request) {

        try {

            supplierService.updateSupplierStatus(
                    supplierCode,
                    request.getStatus()
            );

            return Response
                    .ok(
                            new MessageResponse(
                                    "Supplier status updated successfully."
                            )
                    )
                    .build();

        } catch (IllegalArgumentException e) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(
                            new ErrorResponse(
                                    e.getMessage()
                            )
                    )
                    .build();
        }
    }


    // =========================================
    // ERROR RESPONSE
    // =========================================

    public static class ErrorResponse {

        private String message;

        public ErrorResponse() {
        }

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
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
