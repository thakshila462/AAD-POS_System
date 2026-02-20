package lk.ijse.postmanbackend.repository;

import lk.ijse.postmanbackend.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepo extends JpaRepository<Item,String> {
}
