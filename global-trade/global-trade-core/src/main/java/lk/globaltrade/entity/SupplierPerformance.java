package lk.globaltrade.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "supplier_performance")
public class SupplierPerformance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @OneToOne
    @JoinColumn(
            name = "supplier_id",
            nullable = false,
            unique = true
    )
    private Supplier supplier;

    @Column(name = "quality_score", nullable = false)
    private double qualityScore;

    @Column(name = "delivery_score", nullable = false)
    private double deliveryScore;

    @Column(name = "reliability_score", nullable = false)
    private double reliabilityScore;

    @Column(name = "overall_score", nullable = false)
    private double overallScore;

    public SupplierPerformance() {
    }

    public SupplierPerformance(
            Supplier supplier,
            double qualityScore,
            double deliveryScore,
            double reliabilityScore
    ) {
        this.supplier = supplier;
        this.qualityScore = qualityScore;
        this.deliveryScore = deliveryScore;
        this.reliabilityScore = reliabilityScore;

        this.overallScore =
                (qualityScore +
                        deliveryScore +
                        reliabilityScore) / 3.0;
    }

    public int getId() {
        return id;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public double getQualityScore() {
        return qualityScore;
    }

    public void setQualityScore(double qualityScore) {
        this.qualityScore = qualityScore;
    }

    public double getDeliveryScore() {
        return deliveryScore;
    }

    public void setDeliveryScore(double deliveryScore) {
        this.deliveryScore = deliveryScore;
    }

    public double getReliabilityScore() {
        return reliabilityScore;
    }

    public void setReliabilityScore(double reliabilityScore) {
        this.reliabilityScore = reliabilityScore;
    }

    public double getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(double overallScore) {
        this.overallScore = overallScore;
    }

}
