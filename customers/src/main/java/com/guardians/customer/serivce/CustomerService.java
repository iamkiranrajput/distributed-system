package com.guardians.customer.serivce;

import com.guardians.customer.dto.CustomerRegistrationRequest;
import com.guardians.customer.entity.Customer;
import com.guardians.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public record CustomerService(CustomerRepository customerRepository){

    public void registerCustomer(CustomerRegistrationRequest request){

        Customer customer= Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .build();

        customerRepository.save(customer);
    }
}
