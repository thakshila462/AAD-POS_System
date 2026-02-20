package lk.ijse.postmanbackend.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "orders")
public class PlaceOrder {

    @Id
    private String orderId;

    private String customerId;

    private Double total;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderDetails> orderDetails;

    public PlaceOrder() {}

    public PlaceOrder(String orderId, String customerId, Double total) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.total = total;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public Double getTotal() { return total; }
    public List<OrderDetails> getOrderDetails() { return orderDetails; }

    public void setOrderDetails(List<OrderDetails> orderDetails) {
        this.orderDetails = orderDetails;
    }
}
