package micro.account.data.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class ReportDTO {
    private String createdMonth;
    private Long accountCount;
    private BigDecimal totalBalance;
}
