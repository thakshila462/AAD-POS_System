package lk.ijse.postmanbackend.controller;

import jakarta.validation.Valid;
import lk.ijse.postmanbackend.dto.CustomerDTO;
import lk.ijse.postmanbackend.service.CustomerService;
import lk.ijse.postmanbackend.util.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("api/v1/customer")
public class CustomerController {

    private final CustomerService customerService;

    // Constructor Injection
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    //save customer
    @PostMapping
    public ResponseEntity<APIResponse<String>> saveCustomer(
            @RequestBody @Valid CustomerDTO customerDTO) {

        customerService.saveCustomer(customerDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new APIResponse<>(201, "Customer Saved Successfully", null));
    }

    //update customer
    @PutMapping
    public ResponseEntity<APIResponse<String>> updateCustomer(
            @RequestBody @Valid CustomerDTO customerDTO) {

        customerService.updateCustomer(customerDTO);

        return ResponseEntity.ok(
                new APIResponse<>(200, "Customer Updated Successfully", null));
    }

    //delete customer
    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteCustomer(
            @PathVariable String id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok(
                new APIResponse<>(200, "Customer Deleted Successfully", null));
    }

    //get all customers
    @GetMapping
    public ResponseEntity<APIResponse<List<CustomerDTO>>> getAllCustomers() {

        List<CustomerDTO> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(
                new APIResponse<>(200, "Customer List Retrieved Successfully", customers));
    }
}
