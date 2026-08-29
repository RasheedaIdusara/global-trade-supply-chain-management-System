package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.dto.SupplierPerformanceDTO;
import lk.globaltrade.enums.UserStatus;
import lk.globaltrade.service.SupplierPerformanceService;

import java.util.List;

@Stateless
public class SupplierPerformanceServiceBean implements SupplierPerformanceService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<SupplierPerformanceDTO> getAllPerformance() {

        return em.createQuery(
                """
                SELECT new lk.globaltrade.dto.SupplierPerformanceDTO(
                    p.supplier.supplierCode,
                    p.supplier.companyName,
                    p.supplier.country.name,
                    p.qualityScore,
                    p.deliveryScore,
                    p.reliabilityScore,
                    p.overallScore
                )
                FROM SupplierPerformance p
                ORDER BY p.overallScore DESC
                """,
                SupplierPerformanceDTO.class
        ).getResultList();

    }

    @Override
    public Double calculateAverageScore() {

        Double average =
                em.createQuery(
                        "SELECT AVG(sp.overallScore) " +
                                "FROM SupplierPerformance sp",
                        Double.class
                ).getSingleResult();

        return average != null
                ? average
                : 0.0;

    }

    @Override
    public SupplierPerformanceDTO getTopPerformer() {

        List<SupplierPerformanceDTO> result =
                em.createQuery(
                                """
                                SELECT new lk.globaltrade.dto.SupplierPerformanceDTO(
                                    p.supplier.supplierCode,
                                    p.supplier.companyName,
                                    p.supplier.country.name,
                                    p.qualityScore,
                                    p.deliveryScore,
                                    p.reliabilityScore,
                                    p.overallScore
                                )
                                FROM SupplierPerformance p
                                ORDER BY p.overallScore DESC
                                """,
                                SupplierPerformanceDTO.class
                        )
                        .setMaxResults(1)
                        .getResultList();

        return result.isEmpty()
                ? null
                : result.get(0);

    }

    @Override
    public String getAdminEmail() {

        return em.createQuery(
                        """
                        SELECT u.email
                        FROM User u
                        JOIN u.userRoles r
                        WHERE r.role = :role
                          AND u.userStatus = :status
                        ORDER BY u.id ASC
                        """,
                        String.class
                )
                .setParameter("role", "ADMIN")
                .setParameter("status", UserStatus.ACTIVE)
                .setMaxResults(1)
                .getResultStream()
                .findFirst()
                .orElse(null);

    }
}
