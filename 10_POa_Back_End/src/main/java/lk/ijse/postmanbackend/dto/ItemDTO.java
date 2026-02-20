package lk.ijse.postmanbackend.dto;

import jakarta.validation.constraints.*;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ItemDTO {

    @NotBlank(message = "Item Id cannot be null or empty")
    private String id;

    @NotBlank(message = "Item name cannot be empty")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Item name must contain only letters and spaces")
    private String name;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be greater than 0")
    private Double price;

    @Min(value = 0, message = "Quantity cannot be negative")
    private int quantity;
}
