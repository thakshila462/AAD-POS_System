package lk.ijse.postmanbackend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public class PlaceOrderDTO {

    @NotBlank
    @Pattern(regexp = "^O\\d{3,}$", message = "Order ID must be like O001")
    private String orderId;

    @NotBlank
    @Pattern(regexp = "^C\\d{3,}$", message = "Customer ID must be like C001")
    private String customerId;

    @NotEmpty
    @Valid
    private List<OrderDetailsDTO> orderDetails;

    public PlaceOrderDTO() {}

    public PlaceOrderDTO(String orderId, String customerId, List<OrderDetailsDTO> orderDetails) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDetails = orderDetails;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public List<OrderDetailsDTO> getOrderDetails() { return orderDetails; }

    public void setOrderId(String orderId) { this.orderId = orderId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public void setOrderDetails(List<OrderDetailsDTO> orderDetails) { this.orderDetails = orderDetails; }
}
