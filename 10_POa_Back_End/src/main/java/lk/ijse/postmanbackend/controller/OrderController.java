package lk.ijse.postmanbackend.controller;

import jakarta.validation.Valid;
import lk.ijse.postmanbackend.dto.PlaceOrderDTO;
import lk.ijse.postmanbackend.service.OrderService;
import lk.ijse.postmanbackend.util.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    //place order
    @PostMapping
    public ResponseEntity<APIResponse<String>> placeOrder(
            @Valid @RequestBody PlaceOrderDTO dto) {

        orderService.placeOrder(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new APIResponse<>(201, "Order Saved Successfully", null));
    }


   //get all
    @GetMapping
    public ResponseEntity<APIResponse<List<PlaceOrderDTO>>> getAllOrders() {

        List<PlaceOrderDTO> orders = orderService.getAllOrders();

        return ResponseEntity.ok(
                new APIResponse<>(200, "Order List Retrieved Successfully", orders));
    }
}
