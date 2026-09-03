package lk.globaltrade.service;

import lk.globaltrade.dto.SupplierProductResponseDTO;
import lk.globaltrade.entity.SupplierProduct;

import java.util.List;

public interface SupplierProductService {

    List<SupplierProductResponseDTO>
    getProductsBySupplier(String supplierCode);

}
