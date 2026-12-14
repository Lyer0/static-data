package micro.customer.data.service;

import lombok.RequiredArgsConstructor;
import micro.customer.data.dto.CustomerDTO;
import micro.customer.data.entity.Customer;
import micro.customer.data.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository repository;

    private final SecureRandom random = new SecureRandom();

    private String generateCif() {
        String cif;
        do {
            cif = String.format("%017d", random.nextLong(100_000_000_000_000_000L));
        } while (repository.existsByCif(cif));
        return cif;
    }

    private CustomerDTO mappingEntityToDto(Customer customer){
        CustomerDTO cus = new CustomerDTO();
        cus.setCif(customer.getCif());
        cus.setName(customer.getName());
        cus.setEmail(customer.getEmail());
        cus.setAddress(customer.getAddress());
        return cus;
    }

    public List<CustomerDTO> getAll(){
        return repository.findAll().stream()
                .map(this::mappingEntityToDto)
                .toList();
    }

    public CustomerDTO findByCif(String cif){
        return repository.findByCif(cif).map(this::mappingEntityToDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    public void create(CustomerDTO cus){
        Customer customer = new Customer();
        customer.setCif(generateCif());
        customer.setName(cus.getName());
        customer.setEmail(cus.getEmail());
        customer.setAddress(cus.getAddress());
        repository.save(customer);
    }

}
