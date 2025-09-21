package fr.jja.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.jja.erp.model.Customer;


/**
 * Interface Repository qui hérite de JpaRepository.
 * Fournit automatiquement des méthodes CRUD :
 * findAll(), findById(), save(), delete()...
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
