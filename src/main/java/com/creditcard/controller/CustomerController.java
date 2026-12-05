package com.creditcard.controller;

import com.creditcard.dto.CustomerResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @GetMapping("/{id}")
    public CustomerResponse getCustomer(@PathVariable Long id) {
        return new CustomerResponse(id);
    }
}
