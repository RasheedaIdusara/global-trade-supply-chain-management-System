package lk.globaltrade.service;

import lk.globaltrade.entity.PurchaseOrder;

public interface PurchaseOrderService {

    PurchaseOrder createPurchaseOrder(
            String supplierCode,
            String productCode,
            int quantity,
            String warehouseCode,
            int carrierId
    );

}
