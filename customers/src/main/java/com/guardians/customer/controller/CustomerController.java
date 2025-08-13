package com.guardians.customer.controller;


import com.guardians.customer.dto.CustomerRegistrationRequest;
import com.guardians.customer.serivce.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequestMapping("api/v1/customer")
public record CustomerController(CustomerService customerService) {

    @PostMapping("/register")
    public void registerCustomer(@RequestBody CustomerRegistrationRequest customer){
        log.info("Customer Registration {}",customer);

        customerService.registerCustomer(customer);


    }
}
