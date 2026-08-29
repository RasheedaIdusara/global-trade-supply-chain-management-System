package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.entity.Country;
import lk.globaltrade.service.CountryService;

import java.util.List;
@Stateless
public class CountryServiceBean implements CountryService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Country> getAllCountries() {

        return em.createQuery(
                "SELECT c FROM Country c ORDER BY c.name",
                Country.class
        ).getResultList();

    }
}
