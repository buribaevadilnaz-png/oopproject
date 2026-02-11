package service;

import domain.Customer;
import repository.CustomerRepository;
import java.util.List;

public class CustomerService {
    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void addCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Покупатель не может быть null");
        }
        if (customerRepository.existsById(customer.getId())) {
            throw new IllegalArgumentException("Покупатель с ID " + customer.getId() + " уже существует");
        }
        if (customerRepository.findByEmail(customer.getEmail()) != null) {
            throw new IllegalArgumentException("Покупатель с email " + customer.getEmail() + " уже существует");
        }
        customerRepository.add(customer);
    }

    public Customer getCustomerById(int id) {
        Customer customer = customerRepository.findById(id);
        if (customer == null) {
            throw new IllegalArgumentException("Покупатель с ID " + id + " не найден");
        }
        return customer;
    }

    public Customer getCustomerByEmail(String email) {
        Customer customer = customerRepository.findByEmail(email);
        if (customer == null) {
            throw new IllegalArgumentException("Покупатель с email " + email + " не найден");
        }
        return customer;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public void updateCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Покупатель не может быть null");
        }
        if (!customerRepository.existsById(customer.getId())) {
            throw new IllegalArgumentException("Покупатель с ID " + customer.getId() + " не найден");
        }
        customerRepository.update(customer);
    }

    public void deleteCustomer(int id) {
        if (!customerRepository.existsById(id)) {
            throw new IllegalArgumentException("Покупатель с ID " + id + " не найден");
        }
        customerRepository.delete(id);
    }
}