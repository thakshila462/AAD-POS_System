package lk.ijse.postmanbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;


public class CustomerDTO {

    @NotNull(message = "Customer Id idd not null")
    private String id;

    @NotBlank
    @Pattern(regexp = "^[a-zA-Z\\s]+$",message = "Customer name is incorrect")
    private String name;

    @Size(min = 10,max = 100,message = "min 10 & max 100")
    private String address;

    public CustomerDTO() {}

    public CustomerDTO(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }



}
