package micro.customer.data.controller;

import lombok.RequiredArgsConstructor;
import micro.customer.data.dto.CustomerDTO;
import micro.customer.data.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @GetMapping("/getAll")
    public List<CustomerDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{cif}")
    public CustomerDTO findByCif(@PathVariable String cif) {
        return service.findByCif(cif);
    }

    @PostMapping("/create")
    public void create(@RequestBody CustomerDTO cus) {
        service.create(cus);
    }
}
