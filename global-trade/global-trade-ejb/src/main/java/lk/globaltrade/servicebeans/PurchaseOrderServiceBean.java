package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.annotation.Audited;
import lk.globaltrade.context.AuditContext;
import lk.globaltrade.entity.*;
import lk.globaltrade.enums.PurchaseOrderStatus;
import lk.globaltrade.enums.ShipmentStatus;
import lk.globaltrade.exception.CarrierNotFoundException;
import lk.globaltrade.exception.WarehouseNotFoundException;
import lk.globaltrade.service.PurchaseOrderService;

import java.time.LocalDate;

@Stateless
public class PurchaseOrderServiceBean implements PurchaseOrderService {

    @PersistenceContext
    private EntityManager em;

    @Inject
    private AuditContext auditContext;

    @Override
    @Audited
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public PurchaseOrder createPurchaseOrder(String supplierCode, String productCode, int quantity,String warehouseCode,int carrierId) {

        // =========================================
        // VALIDATE QUANTITY
        // =========================================

        if (quantity <= 0) {

            throw new IllegalArgumentException(
                    "Quantity must be greater than zero."
            );

        }


        // =========================================
        // FIND SUPPLIER
        // =========================================

        Supplier supplier =
                em.createQuery(
                                "SELECT s FROM Supplier s " +
                                        "WHERE s.supplierCode = :code",
                                Supplier.class
                        )
                        .setParameter(
                                "code",
                                supplierCode
                        )
                        .getResultStream()
                        .findFirst()
                        .orElse(null);


        if (supplier == null) {

            throw new IllegalArgumentException(
                    "Supplier not found."
            );

        }


        // =========================================
        // FIND SUPPLIER PRODUCT
        // =========================================

        SupplierProduct supplierProduct =
                em.createQuery(
                                """
                                SELECT sp
                                FROM SupplierProduct sp
                                JOIN FETCH sp.supplier
                                JOIN FETCH sp.product
                                WHERE sp.supplier.supplierCode = :supplierCode
                                AND sp.product.productCode = :productCode
                                """,
                                SupplierProduct.class
                        )
                        .setParameter(
                                "supplierCode",
                                supplierCode
                        )
                        .setParameter(
                                "productCode",
                                productCode
                        )
                        .getResultStream()
                        .findFirst()
                        .orElse(null);


        if (supplierProduct == null) {

            throw new IllegalArgumentException(
                    "Selected product is not available from this supplier."
            );

        }




        // =========================================
        // GET PRODUCT
        // =========================================

        Product product =
                supplierProduct.getProduct();



        // =========================================
        // FIND WAREHOUSE
        // =========================================

        Warehouse warehouse =
                em.createQuery(
                                """
                                SELECT w
                                FROM Warehouse w
                                WHERE w.warehouseCode = :code
                                """,
                                Warehouse.class
                        )
                        .setParameter(
                                "code",
                                warehouseCode
                        )
                        .getResultStream()
                        .findFirst()
                        .orElse(null);


        if (warehouse == null) {

            throw new WarehouseNotFoundException(
                    "Warehouse not found."
            );
        }

        // =========================================
        // FIND CARRIER
        // =========================================

        Carrier carrier =
                em.find(
                        Carrier.class,
                        carrierId
                );


        if (carrier == null) {

            throw new CarrierNotFoundException(
                    "Carrier not found."
            );
        }

        // =========================================
        // GENERATE PURCHASE ORDER CODE
        // =========================================

        String purchaseOrderCode =
                generatePurchaseOrderCode();


        // =========================================
        // CREATE PURCHASE ORDER
        // =========================================

        PurchaseOrder purchaseOrder =
                new PurchaseOrder(
                        purchaseOrderCode,
                        supplier,
                        LocalDate.now(),
                        PurchaseOrderStatus.PENDING
                );


        // =========================================
        // CREATE PURCHASE ORDER ITEM
        // =========================================

        PurchaseOrderItem item =
                new PurchaseOrderItem(
                        purchaseOrder,
                        product,
                        quantity,
                        supplierProduct.getUnitPrice()
                );


        // =========================================
        // CONNECT ORDER AND ITEM
        // =========================================

        purchaseOrder.addItem(item);


        // =========================================
        // SAVE PURCHASE ORDER
        // =========================================

        em.persist(purchaseOrder);

        // =========================================
        // GENERATE SHIPMENT CODE
        // =========================================

        String shipmentCode =
                generateShipmentCode();


        // =========================================
        // CREATE SHIPMENT
        // =========================================

        Shipment shipment =
                new Shipment(
                        shipmentCode,
                        purchaseOrder,
                        warehouse,
                        carrier,
                        LocalDate.now(),
                        ShipmentStatus.CREATED
                );


        // =========================================
        // SAVE SHIPMENT
        // =========================================

        em.persist(shipment);

        // =========================================
        // AUDIT
        // =========================================

        auditContext.setAction(
                "PURCHASE_ORDER_AND_SHIPMENT_CREATE"
        );

        auditContext.setDescription(
                "Created purchase order " +
                        purchaseOrderCode +
                        " and shipment " +
                        shipmentCode +
                        " for supplier " +
                        supplierCode +
                        ", warehouse " +
                        warehouseCode +
                        ", carrier " +
                        carrierId
        );


        return purchaseOrder;

    }

    private String generatePurchaseOrderCode() {

        String lastCode =
                em.createQuery(
                                """
                                SELECT MAX(p.purchaseOrderCode)
                                FROM PurchaseOrder p
                                """,
                                String.class
                        )
                        .getSingleResult();

        if (lastCode == null) {
            return "PO001";
        }

        int lastNumber =
                Integer.parseInt(
                        lastCode.substring(2)
                );

        return String.format(
                "PO%03d",
                lastNumber + 1
        );
    }


    private String generateShipmentCode() {

        String lastCode =
                em.createQuery(
                                """
                                SELECT MAX(s.shipmentCode)
                                FROM Shipment s
                                """,
                                String.class
                        )
                        .getSingleResult();


        if (lastCode == null) {

            return "SH001";
        }


        int lastNumber =
                Integer.parseInt(
                        lastCode.substring(2)
                );


        return String.format(
                "SH%03d",
                lastNumber + 1
        );
    }
}
