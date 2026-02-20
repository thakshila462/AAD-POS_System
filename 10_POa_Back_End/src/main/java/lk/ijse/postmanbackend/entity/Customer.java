package lk.ijse.postmanbackend.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
public class Customer {
    @Id
    private String id;
    private String name;
    private String address;


}
