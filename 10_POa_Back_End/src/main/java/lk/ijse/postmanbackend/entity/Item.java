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
public class Item {
    @Id
    private String id;
    private String name;
    private Double price;
    private int quantity;
}
