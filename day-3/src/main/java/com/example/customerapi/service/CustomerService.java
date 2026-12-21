package com.example.customerapi.service;

import com.example.customerapi.dto.CustomerRequest;
import com.example.customerapi.dto.CustomerResponse;
import com.example.customerapi.model.Customer;
import com.example.customerapi.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<CustomerResponse> findAll() {
        List<Customer> customers = repository.findAll();
        List<CustomerResponse> responses = new ArrayList<>();

        for (Customer customer : customers) {
            responses.add(toResponse(customer));
        }

        return responses;
    }

    public CustomerResponse findById(Long id) {
        Customer customer = repository.findById(id).orElseThrow(NoSuchElementException::new);
        return toResponse(customer);
    }

    public CustomerResponse create(CustomerRequest request) {
        Customer customer = new Customer(null, request.getName(), request.getEmail());
        Customer savedCustomer = repository.save(customer);
        return toResponse(savedCustomer);
    }

    public CustomerResponse update(Long id, CustomerRequest request) {
        if (repository.findById(id).isEmpty()) {
            throw new NoSuchElementException();
        }

        Customer customer = new Customer(id, request.getName(), request.getEmail());
        Customer savedCustomer = repository.save(customer);
        return toResponse(savedCustomer);
    }

    public void delete(Long id) {
        boolean deleted = repository.deleteById(id);
        if (!deleted) {
            throw new NoSuchElementException();
        }
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getEmail());
    }
}
