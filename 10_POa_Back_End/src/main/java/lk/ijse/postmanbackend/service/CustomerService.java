package lk.ijse.postmanbackend.service;

import lk.ijse.postmanbackend.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {
    public void  saveCustomer(CustomerDTO customerDTO);
    public  void updateCustomer(CustomerDTO customerDTO);
    public void  deleteCustomer(String id );

    List<CustomerDTO> getAllCustomers();
}
