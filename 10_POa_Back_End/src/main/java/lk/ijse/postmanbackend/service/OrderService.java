package lk.ijse.postmanbackend.service;

import lk.ijse.postmanbackend.dto.PlaceOrderDTO;
import java.util.List;

public interface OrderService {

    void placeOrder(PlaceOrderDTO orderDTO);

    List<PlaceOrderDTO> getAllOrders();
}
