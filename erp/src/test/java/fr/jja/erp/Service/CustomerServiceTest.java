package fr.jja.erp.Service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import fr.jja.erp.model.Customer;
import fr.jja.erp.repository.CustomerRepository;
import fr.jja.erp.service.CustomerService;
import fr.jja.erp.service.CustomerServiceImpl;

class CustomerServiceTest {

	private CustomerRepository repository = mock(CustomerRepository.class);
    private CustomerService service = new CustomerServiceImpl(repository);

	
    @Test
    void testFindById() {
        // Arrange
        Customer customer = new Customer("Smith", "smith@test.com");
        customer.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(customer));

        // Act
        Optional<Customer> result = service.getById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Smith", result.get().getName());
    }

    @Test
    void testSaveCustomer() {
        Customer customer = new Customer("Alice", "alice@test.com");
        when(repository.save(any(Customer.class))).thenReturn(customer);

        Customer saved = service.save(customer);

        assertNotNull(saved);
        assertEquals("Alice", saved.getName());
    }

}
