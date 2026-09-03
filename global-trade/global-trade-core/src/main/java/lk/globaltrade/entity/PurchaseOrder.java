package lk.globaltrade.entity;

import jakarta.persistence.*;
import lk.globaltrade.enums.PurchaseOrderStatus;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "purchase_orders",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = "purchase_order_code"
                )
        }
)
public class PurchaseOrder implements Serializable {

    @Id
    @Column(
            name = "purchase_order_code",
            length = 10
    )
    private String purchaseOrderCode;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "supplier_code",
            referencedColumnName = "supplier_code",
            nullable = false
    )
    private Supplier supplier;


    @Column(
            name = "order_date",
            nullable = false
    )
    private LocalDate orderDate;


    @Enumerated(EnumType.STRING)
    @Column(
            name = "status",
            nullable = false,
            length = 45
    )
    private PurchaseOrderStatus status;


    @OneToMany(
            mappedBy = "purchaseOrder",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<PurchaseOrderItem> items =
            new ArrayList<>();


    public PurchaseOrder() {
    }


    public PurchaseOrder(
            String purchaseOrderCode,
            Supplier supplier,
            LocalDate orderDate,
            PurchaseOrderStatus status
    ) {
        this.purchaseOrderCode = purchaseOrderCode;
        this.supplier = supplier;
        this.orderDate = orderDate;
        this.status = status;
    }


    public String getPurchaseOrderCode() {
        return purchaseOrderCode;
    }

    public void setPurchaseOrderCode(String purchaseOrderCode) {
        this.purchaseOrderCode = purchaseOrderCode;
    }


    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }


    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }


    public PurchaseOrderStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseOrderStatus status) {
        this.status = status;
    }


    public List<PurchaseOrderItem> getItems() {
        return items;
    }

    public void setItems(List<PurchaseOrderItem> items) {
        this.items = items;
    }


    public void addItem(PurchaseOrderItem item) {

        items.add(item);

        item.setPurchaseOrder(this);
    }


    public void removeItem(PurchaseOrderItem item) {

        items.remove(item);

        item.setPurchaseOrder(null);
    }

}
