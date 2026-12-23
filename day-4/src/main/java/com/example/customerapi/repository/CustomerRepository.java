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
        return customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst();
    }
    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(nextId++);
            customers.add(customer);
            return customer;
        }
        for (int index = 0; index < customers.size(); index++) {
            if (customers.get(index).getId().equals(customer.getId())) {
                customers.set(index, customer);
                return customer;
            }
        }
        customers.add(customer);
        return customer;
    }
    public boolean deleteById(Long id) {
        for (int index = 0; index < customers.size(); index++) {
            if (customers.get(index).getId().equals(id)) {
                customers.remove(index);
                return true;
            }
        }
        return false;
    }
}
