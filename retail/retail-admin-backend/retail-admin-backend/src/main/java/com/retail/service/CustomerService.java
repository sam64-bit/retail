package com.retail.service;

import com.retail.entity.Customer;
import com.retail.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer addCustomer(Customer customer) {
        return repository.save(customer);
    }
    // ================= UPDATE CUSTOMER =================

    public Customer updateCustomer(
            Long id,
            Customer updatedCustomer
    ) {

        Customer existing =
                repository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer not found"
                                )
                        );

        existing.setName(
                updatedCustomer.getName()
        );

        existing.setEmail(
                updatedCustomer.getEmail()
        );

        existing.setPhone(
                updatedCustomer.getPhone()
        );

        existing.setAddress(
                updatedCustomer.getAddress()
        );

        return repository.save(
                existing
        );
    }

// ================= DELETE CUSTOMER =================

    public void deleteCustomer(
            Long id
    ) {

        Customer customer =
                repository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer not found"
                                )
                        );

        repository.delete(
                customer
        );
    }
}