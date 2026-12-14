package micro.account.data.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class InterestService {
    private static final Map<String, BigDecimal> RATES = Map.of(
            "SAVINGS", new BigDecimal("0.04"),
            "CHECKING", new BigDecimal("0.005"));

    public boolean isSupported(String accountType) {
        return RATES.containsKey(accountType);
    }

    public BigDecimal calculate(String accountType, BigDecimal balance) {
        BigDecimal rate = RATES.get(accountType);
        if (rate == null) {
            throw new IllegalArgumentException("Unknown account type: " + accountType);
        }
        return balance.multiply(rate);
    }
}
