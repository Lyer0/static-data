package micro.account.data.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public class AccountDTO {
    private String accountNumber;
    private String cif;
    private String accountType;
    private BigDecimal balance;
    private String currency;
    private Instant createdAt;
}
