package fr.jja.erp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.jja.erp.model.Customer;
import fr.jja.erp.repository.CustomerRepository;

/**
 * Implémentation de l’interface CustomerService
 */
@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Customer> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Customer> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Customer save(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
