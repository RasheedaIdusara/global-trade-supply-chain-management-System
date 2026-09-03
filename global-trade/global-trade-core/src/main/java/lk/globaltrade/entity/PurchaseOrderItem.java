package lk.globaltrade.entity;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(
        name = "purchase_order_items"
)
public class PurchaseOrderItem implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int purchaseOrderItemId;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "purchase_order_code",
            nullable = false
    )
    private PurchaseOrder purchaseOrder;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "products_code",
            nullable = false
    )
    private Product product;


    @Column(
            nullable = false
    )
    private int quantity;


    @Column(
            name = "unit_price",
            nullable = false
    )
    private Double unitPrice;


    public PurchaseOrderItem() {
    }


    public PurchaseOrderItem(
            PurchaseOrder purchaseOrder,
            Product product,
            int quantity,
            Double unitPrice
    ) {
        this.purchaseOrder = purchaseOrder;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }


    public int getPurchaseOrderItemId() {
        return purchaseOrderItemId;
    }

    public void setPurchaseOrderItemId(int purchaseOrderItemId) {
        this.purchaseOrderItemId = purchaseOrderItemId;
    }


    public PurchaseOrder getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(
            PurchaseOrder purchaseOrder
    ) {
        this.purchaseOrder = purchaseOrder;
    }


    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }


    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

}
