package micro.customer.data;

import micro.customer.data.entity.Customer;
import micro.customer.data.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustomerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerApplication.class, args);
    }

    @Bean
    CommandLineRunner seedCustomers(CustomerRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new Customer(null, "00000000000000001", "Rakha", "rakha@mail.com", "Depok"),
                        new Customer(null, "00000000000000002","Tri", "tri@mail.com", "Jakarta"),
                        new Customer(null, "00000000000000003","Fadillah", "fadillah@mail.com", "Bandung")));
            }
        };
    }
}
