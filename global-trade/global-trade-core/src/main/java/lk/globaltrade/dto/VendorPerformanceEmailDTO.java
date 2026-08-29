package lk.globaltrade.dto;

import java.io.Serializable;

public class VendorPerformanceEmailDTO implements Serializable {

    private String email;
    private String supplierName;
    private Double averageScore;
    private String topPerformer;
    private Double topPerformerScore;

    public VendorPerformanceEmailDTO() {
    }

    public VendorPerformanceEmailDTO(
            String email,
            String supplierName,
            Double averageScore,
            String topPerformer,
            Double topPerformerScore
    ) {
        this.email = email;
        this.supplierName = supplierName;
        this.averageScore = averageScore;
        this.topPerformer = topPerformer;
        this.topPerformerScore = topPerformerScore;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public Double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(Double averageScore) {
        this.averageScore = averageScore;
    }

    public String getTopPerformer() {
        return topPerformer;
    }

    public void setTopPerformer(String topPerformer) {
        this.topPerformer = topPerformer;
    }

    public Double getTopPerformerScore() {
        return topPerformerScore;
    }

    public void setTopPerformerScore(Double topPerformerScore) {
        this.topPerformerScore = topPerformerScore;
    }

}

