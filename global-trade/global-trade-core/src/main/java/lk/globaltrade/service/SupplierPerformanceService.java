package lk.globaltrade.service;

import jakarta.ejb.Local;
import lk.globaltrade.dto.SupplierPerformanceDTO;

import java.util.List;

@Local
public interface SupplierPerformanceService {

    List<SupplierPerformanceDTO> getAllPerformance();

    Double calculateAverageScore();

    SupplierPerformanceDTO getTopPerformer();

    String getAdminEmail();



}
