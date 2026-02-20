package lk.ijse.postmanbackend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_details")
public class OrderDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemId;
    private Integer quantity;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private PlaceOrder order;

    public OrderDetails() {}

    public OrderDetails(String itemId, Integer quantity, Double price, PlaceOrder order) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.price = price;
        this.order = order;
    }

    public String getItemId() { return itemId; }
    public Integer getQuantity() { return quantity; }
    public Double getPrice() { return price; }
}
