package Heng.spring.banking.service;

import org.springframework.stereotype.Service;
import Heng.spring.banking.dto.CustomerRequest;
import Heng.spring.banking.dto.CustomerResponse;

import java.util.List;

@Service
public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest customerRequest);

    List<CustomerResponse> getAllCustomer();

    CustomerResponse getCustomerById(Long id);

    CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest);

    void deleteCustomer(Long id);
}
