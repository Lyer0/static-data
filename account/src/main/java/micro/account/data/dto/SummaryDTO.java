package micro.account.data.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class SummaryDTO {
    private String cif;
    private Long accountCount;
    private BigDecimal totalBalance;
    private Map<String, List<String>> accountNumbersByType;

    public SummaryDTO(String cif, Long accountCount, BigDecimal totalBalance) {
        this.cif = cif;
        this.accountCount = accountCount;
        this.totalBalance = totalBalance;
    }
}
