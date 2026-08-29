package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.interceptor.Interceptors;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.annotation.Audited;
import lk.globaltrade.context.AuditContext;
import lk.globaltrade.entity.Country;
import lk.globaltrade.entity.Supplier;
import lk.globaltrade.entity.SupplierPerformance;
import lk.globaltrade.enums.SupplierStatus;
import lk.globaltrade.interceptor.AuditLogInterceptor;
import lk.globaltrade.interceptor.SupplierValidationInterceptor;
import lk.globaltrade.service.SupplierService;

import java.util.List;

@Stateless
public class SupplierServiceBean implements SupplierService {

    @PersistenceContext
    private EntityManager em;

    @Inject
    private AuditContext auditContext;

    private String generateSupplierCode() {

        Long count =
                em.createQuery(
                        "SELECT COUNT(s) FROM Supplier s",
                        Long.class
                ).getSingleResult();

        return String.format(
                "SUP%04d",
                count + 1
        );
    }

    @Override
    @Audited
    public Supplier registerSupplier(String companyName, String email, String contact, int countryId) {

        // Check duplicate email
        if (isEmailExists(email)) {
            throw new IllegalArgumentException(
                    "Supplier email already exists."
            );
        }


        // Find country
        Country country =
                em.find(Country.class, countryId);

        if (country == null) {
            throw new IllegalArgumentException(
                    "Country not found."
            );
        }


        // Generate supplier code
        String supplierCode =
                generateSupplierCode();


        // Create supplier
        Supplier supplier =
                new Supplier(
                        supplierCode,
                        companyName,
                        email,
                        contact,
                        country,
                        SupplierStatus.ACTIVE
                );


        // Save supplier
        em.persist(supplier);

        auditContext.setAction("SUPPLIER_REGISTER");
        auditContext.setDescription(
                "Register new supplier: " + companyName
        );


        // Create default supplier performance
        SupplierPerformance performance =
                new SupplierPerformance(
                        supplier,
                        5.0,
                        5.0,
                        5.0
                );


        // Save performance
        em.persist(performance);

        return supplier;

    }

    @Override
    public List<Supplier> getAllSuppliers() {

        return em.createQuery(
                "SELECT s FROM Supplier s " +
                        "ORDER BY s.id DESC",
                Supplier.class
        ).getResultList();

    }

    @Override
    public Supplier getSupplierByCode(String supplierCode) {

        return em.createQuery(
                        "SELECT s FROM Supplier s " +
                                "WHERE s.supplierCode = :code",
                        Supplier.class
                )
                .setParameter("code", supplierCode)
                .getResultStream()
                .findFirst()
                .orElse(null);

    }

    @Override
    public boolean isEmailExists(String email) {

        Long count =
                em.createQuery(
                                "SELECT COUNT(s) FROM Supplier s " +
                                        "WHERE s.email = :email",
                                Long.class
                        )
                        .setParameter("email", email)
                        .getSingleResult();

        return count > 0;
    }

    @Override
    @Audited
    public void updateSupplierStatus(String supplierCode, SupplierStatus status) {

        Supplier supplier =
                getSupplierByCode(supplierCode);

        if (supplier == null) {
            throw new IllegalArgumentException(
                    "Supplier not found."
            );
        }

        supplier.setStatus(status);

        auditContext.setAction("SUPPLIER_STATUS_UPDATE");
        auditContext.setDescription(
                "Update supplier " +
                        supplierCode +
                        " status to " +
                        status
        );

    }

    @Override
    public long getSupplierCount() {

        return em.createQuery(
                "SELECT COUNT(s) FROM Supplier s",
                Long.class
        ).getSingleResult();

    }

    @Override
    public long getActiveSupplierCount() {

        return em.createQuery(
                        "SELECT COUNT(s) FROM Supplier s " +
                                "WHERE s.status = :status",
                        Long.class
                )
                .setParameter(
                        "status",
                        SupplierStatus.ACTIVE
                )
                .getSingleResult();

    }

    @Override
    public long getInactiveSupplierCount() {

        return em.createQuery(
                        "SELECT COUNT(s) FROM Supplier s " +
                                "WHERE s.status = :status",
                        Long.class
                )
                .setParameter(
                        "status",
                        SupplierStatus.INACTIVE
                )
                .getSingleResult();

    }


}
