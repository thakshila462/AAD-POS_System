package lk.ijse.postmanbackend.repository;

import lk.ijse.postmanbackend.entity.PlaceOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<PlaceOrder, String> {
}
