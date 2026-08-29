package lk.globaltrade.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;

@Entity
@Table(name = "products")
public class Product implements Serializable {

    @Id
    @Column(length = 10)
    private String productCode;

    @Column(nullable = false, length = 100)
    private String productName;

    @Column(length = 100)
    private String category;

    public Product() {
    }

    public Product(
            String productCode,
            String productName,
            String category
    ) {
        this.productCode = productCode;
        this.productName = productName;
        this.category = category;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

}
