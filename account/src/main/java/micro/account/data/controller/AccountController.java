package micro.account.data.controller;

import lombok.RequiredArgsConstructor;
import micro.account.data.dto.AccountDTO;
import micro.account.data.dto.RebalanceDTO;
import micro.account.data.dto.SummaryDTO;
import micro.account.data.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @GetMapping("/getAll")
    public List<AccountDTO> getAll() {
        return service.getAll();
    }

    @PostMapping("/create")
    public void create(@RequestBody AccountDTO req) {
        service.create(req);
    }

    @PostMapping("/{accountNumber}/deposit")
    public Object deposit(@PathVariable String accountNumber, @RequestBody RebalanceDTO reb) {
        BigDecimal updated = service.deposit(accountNumber, reb.getAmount());
        return String.format("Update Balance to :  %s", updated.toPlainString());
    }

    @PostMapping("/{accountNumber}/withdraw")
    public Object withdraw(@PathVariable String accountNumber, @RequestBody RebalanceDTO reb) {
        BigDecimal updated = service.withdraw(accountNumber, reb.getAmount());
        return String.format("Update Balance to : %s", updated.toPlainString());
    }

    @GetMapping("/{accountNumber}/interest")
    public Object interest(@PathVariable String accountNumber) {
        return service.interest(accountNumber);
    }

    @GetMapping("/customer/{cif}/summary")
    public SummaryDTO summary(@PathVariable String cif) {
        return service.summary(cif);
    }

    @GetMapping("/report")
    public Map<String, Object> report() {
        return service.report();
    }
}
