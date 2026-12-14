package micro.account.data.service;

import lombok.RequiredArgsConstructor;
import micro.account.data.dto.AccountDTO;
import micro.account.data.dto.SummaryDTO;
import micro.account.data.entity.Account;
import micro.account.data.repository.AccountRepository;
import micro.account.data.util.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repository;
    private final ClientService clientService;
    private final InterestService interestService;

    private final SecureRandom random = new SecureRandom();

    private String generateAccountNumber() {
        String number;
        do {
            number = String.format("%010d", Math.abs(random.nextLong() % 10_000_000_000L));
        } while (repository.existsByAccountNumber(number));
        return number;
    }

    private AccountDTO mappingEntityToDto(Account account) {
        AccountDTO acc = new AccountDTO();
        acc.setAccountNumber(account.getAccountNumber());
        acc.setCif(account.getCif());
        acc.setAccountType(account.getAccountType());
        acc.setBalance(account.getBalance());
        acc.setCurrency(account.getCurrency());
        acc.setCreatedAt(account.getCreatedAt());
        return acc;
    }

    public AccountDTO findById(Long id) {
        return repository.findById(id).map(this::mappingEntityToDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, Constants.ACCOUNT_NOT_FOUND));
    }

    public List<AccountDTO> getAll(){
        return repository.findAll().stream()
                .map(this::mappingEntityToDto)
                .toList();
    }

    public void create(AccountDTO acc) {
        if (clientService.getCustomer(acc.getCif()) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer does not exist");
        }
        String type = acc.getAccountType().toUpperCase();
        if (!interestService.isSupported(type)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Account Type must be SAVINGS or CHECKING");
        }
        BigDecimal balance = acc.getBalance() == null ? BigDecimal.ZERO : acc.getBalance();
        if (balance.signum() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Initial balance cannot be negative");
        }
        Account account = new Account();
        account.setAccountNumber(generateAccountNumber());
        account.setCif(acc.getCif());
        account.setAccountType(type);
        account.setBalance(balance);
        account.setCreatedAt(Instant.now());
        repository.save(account);
    }

    public BigDecimal deposit(String accountNumber, BigDecimal amount) {
        Account account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, Constants.ACCOUNT_NOT_FOUND));
        account.setBalance(account.getBalance().add(amount));
        return repository.save(account).getBalance();
    }

    public BigDecimal withdraw(String accountNumber, BigDecimal amount) {
        Account account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, Constants.ACCOUNT_NOT_FOUND));
        if (account.getBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));
        return repository.save(account).getBalance();
    }

    public BigDecimal interest(String accountNumber) {
        Account account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, Constants.ACCOUNT_NOT_FOUND));
        return interestService.calculate(account.getAccountType(),account.getBalance());
    }

    public SummaryDTO summary(String cif) {
        List<Account> accounts = repository.findByCif(cif);

        BigDecimal total = accounts.stream()
                .map(Account::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, List<String>> numbersByType = accounts.stream()
                .collect(Collectors.groupingBy(Account::getAccountType,
                        Collectors.mapping(Account::getAccountNumber, Collectors.toList())));
        SummaryDTO sum = new SummaryDTO();
        sum.setCif(cif);
        sum.setAccountCount((long) accounts.size());
        sum.setTotalBalance(total);
        sum.setAccountNumbersByType(numbersByType);

        return sum;
    }

    public Map<String, Object> report() {
        return Map.of(
                "totalBalancePerCustomer", repository.totalBalancePerCustomer().stream().map(this::mappingBalanceCustomer).toList(),
                "customersWithoutAccount", repository.customersWithoutAccount().stream()
                        .map(c -> Map.of("cif", c.getCif(), "name", c.getName())).toList(),
                "createdPerMonth", repository.createdPerMonth().stream()
                        .map(v -> Map.of(
                                "createdMonth", v.getCreatedMonth(),
                                "accountCount", v.getAccountCount(),
                                "totalBalance", v.getTotalBalance()))
                        .toList());
    }

    private Map<String, Object> mappingBalanceCustomer(SummaryDTO v) {
        return Map.of("cif", v.getCif(),
                "accountCount", v.getAccountCount(), "totalBalance", v.getTotalBalance());
    }
}