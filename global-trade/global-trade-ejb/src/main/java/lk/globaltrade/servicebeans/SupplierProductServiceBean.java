package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.dto.SupplierProductResponseDTO;
import lk.globaltrade.entity.SupplierProduct;
import lk.globaltrade.service.SupplierProductService;

import java.util.List;

@Stateless
public class SupplierProductServiceBean implements SupplierProductService {

    @PersistenceContext
    private EntityManager em;


    @Override
    public List<SupplierProductResponseDTO> getProductsBySupplier(String supplierCode) {

        List<SupplierProduct> supplierProducts =
                em.createQuery(
                                """
                                SELECT sp
                                FROM SupplierProduct sp
                                JOIN FETCH sp.supplier
                                JOIN FETCH sp.product
                                WHERE sp.supplier.supplierCode = :supplierCode
                                """,
                                SupplierProduct.class
                        )
                        .setParameter(
                                "supplierCode",
                                supplierCode
                        )
                        .getResultList();


        return supplierProducts.stream()
                .map(sp ->
                        new SupplierProductResponseDTO(
                                sp.getSupplierProductId(),
                                sp.getSupplier().getSupplierCode(),
                                sp.getProduct().getProductCode(),
                                sp.getProduct().getProductName(),
                                sp.getLeadTimeDays(),
                                sp.getUnitPrice()
                        )
                )
                .toList();

    }
}
