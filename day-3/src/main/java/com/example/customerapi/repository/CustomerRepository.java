package com.example.customerapi.repository;

import com.example.customerapi.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CustomerRepository {
    private final List<Customer> customers = new ArrayList<>();
    private long nextId = 1;

    public List<Customer> findAll() {
        return new ArrayList<>(customers);
    }

    public Optional<Customer> findById(Long id) {
        for (Customer customer : customers) {
            if (customer.getId().equals(id)) {
                return Optional.of(customer);
            }
        }
        return Optional.empty();
    }

    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(nextId);
            nextId++;
            customers.add(customer);
            return customer;
        }

        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(customer.getId())) {
                customers.set(i, customer);
                return customer;
            }
        }

        customers.add(customer);
        return customer;
    }

    public boolean deleteById(Long id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(id)) {
                customers.remove(i);
                return true;
            }
        }
        return false;
    }
}
