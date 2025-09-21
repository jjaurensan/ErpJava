package fr.jja.erp.service;

import java.util.List;
import java.util.Optional;

import fr.jja.erp.model.Customer;

/**
 * Interface définissant les méthodes métiers pour Customer
 */
public interface CustomerService {
    List<Customer> getAll();
    Optional<Customer> getById(Long id);
    Customer save(Customer customer);
    void delete(Long id);
}
