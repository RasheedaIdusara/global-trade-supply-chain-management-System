package lk.globaltrade.service;

import jakarta.ejb.Local;
import lk.globaltrade.entity.Country;

import java.util.List;

@Local
public interface CountryService {

    List<Country> getAllCountries();

}
