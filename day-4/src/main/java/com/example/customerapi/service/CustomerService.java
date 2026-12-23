package com.example.customerapi.service;
import com.example.customerapi.dto.CustomerRequest;
import com.example.customerapi.dto.CustomerResponse;
import com.example.customerapi.exception.CustomerNotFoundException;
import com.example.customerapi.model.Customer;
import com.example.customerapi.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Locale;
@Service
public class CustomerService {
    private static final int MAX_PAGE_SIZE = 100;
    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    public List<CustomerResponse> findAll(String name, String email, int page, int size) {
        validatePage(page, size);
        String nameFilter = normalizeSearchTerm(name);
        String emailFilter = normalizeSearchTerm(email);
        long firstResult = (long) page * size;
        return customerRepository.findAll().stream()
                .filter(customer -> customer.getName().toLowerCase(Locale.ROOT).contains(nameFilter))
                .filter(customer -> customer.getEmail().toLowerCase(Locale.ROOT).contains(emailFilter))
                .skip(firstResult)
                .limit(size)
                .map(CustomerService::toResponse)
                .toList();
    }
    public CustomerResponse findById(Long id) {
        return toResponse(requireCustomer(id));
    }
    public CustomerResponse create(CustomerRequest request) {
        Customer customer = new Customer(null, request.getName(), request.getEmail());
        return toResponse(customerRepository.save(customer));
    }
    public CustomerResponse update(Long id, CustomerRequest request) {
        requireCustomer(id);
        Customer customer = new Customer(id, request.getName(), request.getEmail());
        return toResponse(customerRepository.save(customer));
    }
    public void delete(Long id) {
        if (!customerRepository.deleteById(id)) {
            throw new CustomerNotFoundException(id);
        }
    }
    private Customer requireCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }
    private void validatePage(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("page cannot be less than 0");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("size must be from 1 to " + MAX_PAGE_SIZE);
        }
    }
    private String normalizeSearchTerm(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }
    private static CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getEmail());
    }
}
