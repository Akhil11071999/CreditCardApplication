package com.creditcard.controller;

import com.creditcard.dto.ActivateCardRequest;
import com.creditcard.dto.ActivateCardResponse;
import com.creditcard.dto.CustomerCreateRequest;
import com.creditcard.dto.CustomerCreateResponse;
import com.creditcard.dto.CustomerResponse;
import com.creditcard.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/customers")
    public ResponseEntity<CustomerCreateResponse> registerCustomer(
            @Valid @RequestBody CustomerCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.registerCustomer(request));
    }

    @PostMapping("/register")
    public ResponseEntity<CustomerCreateResponse> registerForCreditCard(
            @Valid @RequestBody CustomerCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.registerCustomer(request));
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomer(id));
    }

    @PostMapping("/activate-card")
    public ResponseEntity<ActivateCardResponse> activateCard(
            @Valid @RequestBody ActivateCardRequest request) {
        return ResponseEntity.ok(customerService.activateCard(request));
    }
}
