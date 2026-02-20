package lk.ijse.postmanbackend.service.Impl;

import lk.ijse.postmanbackend.dto.CustomerDTO;
import lk.ijse.postmanbackend.entity.Customer;
import lk.ijse.postmanbackend.exception.CustomerException;
import lk.ijse.postmanbackend.repository.CustomerRepo;
import lk.ijse.postmanbackend.service.CustomerService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public void saveCustomer(CustomerDTO customerDTO) {

//        customerRepo.save(new Customer(
//                customerDTO.getId(),
//                customerDTO.getName(),
//                customerDTO.getAddress()
//        ));

        if(customerDTO==null){
            throw new NullPointerException("Not supported yet.");

        }
        customerRepo.save(modelMapper.map(customerDTO, Customer.class));
//        throw new UnsupportedOperationException("Not supported yet.");
//        throw new NullPointerException("Not supported yet.");
//        throw new CustomerException("Error saving customer.");
    }

    @Override
    public void updateCustomer(CustomerDTO customerDTO) {

        customerRepo.save(new Customer(
                customerDTO.getId(),
                customerDTO.getName(),
                customerDTO.getAddress()
        ));
    }

    @Override
    public void deleteCustomer(String id) {
        customerRepo.deleteById(id);
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {

        List<Customer> customerList = customerRepo.findAll();

        List<CustomerDTO> dtoList = new ArrayList<>();

        for (Customer customer : customerList) {

            dtoList.add(new CustomerDTO(
                    customer.getId(),
                    customer.getName(),
                    customer.getAddress()
            ));
        }

        return dtoList;
    }
}
