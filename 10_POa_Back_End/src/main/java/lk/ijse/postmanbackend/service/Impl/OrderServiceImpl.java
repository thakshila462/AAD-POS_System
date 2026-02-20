package lk.ijse.postmanbackend.service.Impl;

import lk.ijse.postmanbackend.dto.OrderDetailsDTO;
import lk.ijse.postmanbackend.dto.PlaceOrderDTO;
import lk.ijse.postmanbackend.entity.Item;
import lk.ijse.postmanbackend.entity.OrderDetails;
import lk.ijse.postmanbackend.entity.PlaceOrder;
import lk.ijse.postmanbackend.repository.ItemRepo;
import lk.ijse.postmanbackend.repository.OrderRepo;
import lk.ijse.postmanbackend.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepo;
    private final ItemRepo itemRepo;

    public OrderServiceImpl(OrderRepo orderRepo, ItemRepo itemRepo) {
        this.orderRepo = orderRepo;
        this.itemRepo = itemRepo;
    }

    @Override
    public void placeOrder(PlaceOrderDTO dto) {

        PlaceOrder order = new PlaceOrder(
                dto.getOrderId(),
                dto.getCustomerId(),
                0.0
        );

        List<OrderDetails> detailsList = new ArrayList<>();

        for (OrderDetailsDTO d : dto.getOrderDetails()) {

            Item item = itemRepo.findById(d.getItemId())
                    .orElseThrow(() ->
                            new RuntimeException("Item not found: " + d.getItemId()));

            if (item.getQuantity() < d.getQuantity()) {
                throw new RuntimeException("Not enough stock for: " + d.getItemId());
            }


            item.setQuantity(item.getQuantity() - d.getQuantity());
            itemRepo.save(item);

            OrderDetails detail = new OrderDetails(
                    d.getItemId(),
                    d.getQuantity(),
                    d.getPrice(),
                    order
            );

            detailsList.add(detail);
        }


        double total = detailsList.stream()
                .mapToDouble(d -> d.getQuantity() * d.getPrice())
                .sum();


        order = new PlaceOrder(
                dto.getOrderId(),
                dto.getCustomerId(),
                total
        );

        order.setOrderDetails(detailsList);


        orderRepo.save(order);
    }

    @Override
    public List<PlaceOrderDTO> getAllOrders() {

        return orderRepo.findAll().stream()
                .map(o -> new PlaceOrderDTO(
                        o.getOrderId(),
                        o.getCustomerId(),
                        o.getOrderDetails().stream()
                                .map(d -> new OrderDetailsDTO(
                                        d.getItemId(),
                                        d.getQuantity(),
                                        d.getPrice()
                                ))
                                .collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
    }
}
