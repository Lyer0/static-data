package micro.customer.data.repository;

import micro.customer.data.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByCif(String cif);
    Optional<Customer> findByCif(String cif);
}
