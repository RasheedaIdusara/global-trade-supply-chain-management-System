package lk.globaltrade.dto;

public class SupplierPerformanceDTO {

    private String supplierCode;
    private String companyName;
    private String country;

    private double qualityScore;
    private double deliveryScore;
    private double reliabilityScore;
    private double overallScore;

    public SupplierPerformanceDTO() {
    }

    public SupplierPerformanceDTO(
            String supplierCode,
            String companyName,
            String country,
            double qualityScore,
            double deliveryScore,
            double reliabilityScore,
            double overallScore
    ) {
        this.supplierCode = supplierCode;
        this.companyName = companyName;
        this.country = country;
        this.qualityScore = qualityScore;
        this.deliveryScore = deliveryScore;
        this.reliabilityScore = reliabilityScore;
        this.overallScore = overallScore;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCountry() {
        return country;
    }

    public double getQualityScore() {
        return qualityScore;
    }

    public double getDeliveryScore() {
        return deliveryScore;
    }

    public double getReliabilityScore() {
        return reliabilityScore;
    }

    public double getOverallScore() {
        return overallScore;
    }

}
