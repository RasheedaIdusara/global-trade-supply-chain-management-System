package lk.globaltrade.entity;

import jakarta.persistence.*;
import lk.globaltrade.enums.SupplierStatus;

@Entity
@Table(
        name = "suppliers",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "supplier_code")
        }
)
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "supplier_code", nullable = false, unique = true,length = 10)
    private String supplierCode;

    @Column(
            name = "supplier_company_name",
            nullable = false,
            length = 100
    )
    private String companyName;

    @Column(
            name = "supplier_email",
            nullable = false,
            unique = true,
            length = 100
    )
    private String email;


    @Column(
            name = "supplier_contact",
            length = 20
    )
    private String contact;

    @ManyToOne
    @JoinColumn(name = "supplier_country_id")
    private Country country;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "supplier_status",
            nullable = false,
            length = 20
    )
    private SupplierStatus status;

    public Supplier(String supplierCode, String companyName, String email, String contact, Country country, SupplierStatus status) {
        this.supplierCode = supplierCode;
        this.companyName = companyName;
        this.email = email;
        this.contact = contact;
        this.country = country;
        this.status = status;
    }

    public Supplier() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public SupplierStatus getStatus() {
        return status;
    }

    public void setStatus(SupplierStatus status) {
        this.status = status;
    }
}
