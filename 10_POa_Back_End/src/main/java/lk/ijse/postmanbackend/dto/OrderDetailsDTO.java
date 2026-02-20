package lk.ijse.postmanbackend.dto;

import jakarta.validation.constraints.*;

public class OrderDetailsDTO {

    @NotBlank
    private String itemId;

    @Min(1)
    private Integer quantity;

    @Positive
    private Double price;

    public OrderDetailsDTO() {}

    public OrderDetailsDTO(String itemId, Integer quantity, Double price) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.price = price;
    }

    public String getItemId() { return itemId; }
    public Integer getQuantity() { return quantity; }
    public Double getPrice() { return price; }

    public void setItemId(String itemId) { this.itemId = itemId; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setPrice(Double price) { this.price = price; }
}
