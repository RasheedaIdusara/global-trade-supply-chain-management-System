package lk.globaltrade.service;

import lk.globaltrade.entity.Supplier;
import lk.globaltrade.enums.SupplierStatus;

import java.util.List;

public interface SupplierService {

    Supplier registerSupplier(
            String companyName,
            String email,
            String contact,
            int countryId
    );

    List<Supplier> getAllSuppliers();

    Supplier getSupplierByCode(String supplierCode);

    boolean isEmailExists(String email);

    void updateSupplierStatus(
            String supplierCode,
            SupplierStatus status
    );

    long getSupplierCount();

    long getActiveSupplierCount();

    long getInactiveSupplierCount();


}
