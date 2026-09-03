package lk.globaltrade.resource;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import lk.globaltrade.dto.SupplierProductResponseDTO;
import lk.globaltrade.service.SupplierProductService;

import java.util.List;

@Path("/supplier-products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SupplierProductResource {


    @EJB
    private SupplierProductService supplierProductService;

    @GET
    @Path("/supplier/{supplierCode}")
    public List<SupplierProductResponseDTO>
    getProductsBySupplier(
            @PathParam("supplierCode")
            String supplierCode
    ) {

        return supplierProductService
                .getProductsBySupplier(supplierCode);
    }



}
