package lk.globaltrade.entity;

import jakarta.persistence.*;

import java.io.Serializable;
@Entity
@Table(
        name = "supplier_products",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"supplier_code", "products_code"}
                )
        }
)
public class SupplierProduct implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int supplierProductId;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "supplier_code",
            referencedColumnName = "supplier_code",
            nullable = false
    )
    private Supplier supplier;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "products_code",
            referencedColumnName = "productCode",
            nullable = false
    )
    private Product product;


    @Column(nullable = false)
    private int leadTimeDays;


    @Column(nullable = false)
    private Double unitPrice;


    public SupplierProduct() {
    }


    public SupplierProduct(
            Supplier supplier,
            Product product,
            int leadTimeDays,
            Double unitPrice
    ) {
        this.supplier = supplier;
        this.product = product;
        this.leadTimeDays = leadTimeDays;
        this.unitPrice = unitPrice;
    }


    public int getSupplierProductId() {
        return supplierProductId;
    }

    public void setSupplierProductId(int supplierProductId) {
        this.supplierProductId = supplierProductId;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getLeadTimeDays() {
        return leadTimeDays;
    }

    public void setLeadTimeDays(int leadTimeDays) {
        this.leadTimeDays = leadTimeDays;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

}
