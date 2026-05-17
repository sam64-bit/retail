package com.retail.controller;

import com.retail.entity.Customer;
import com.retail.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CustomerController {

    private final CustomerService service;

    @GetMapping
    public List<Customer> getCustomers() {
        return service.getAllCustomers();
    }

    @PostMapping
    public Customer addCustomer(
            @RequestBody Customer customer
    ) {
        return service.addCustomer(customer);
    }
    // ================= UPDATE CUSTOMER =================

    @PutMapping("/{id}")

    public Customer updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer customer
    ) {

        return service
                .updateCustomer(
                        id,
                        customer
                );
    }

// ================= DELETE CUSTOMER =================

    @DeleteMapping("/{id}")

    public String deleteCustomer(
            @PathVariable Long id
    ) {

        service.deleteCustomer(id);

        return "Customer deleted successfully";
    }
}