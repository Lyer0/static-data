package micro.account.data.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RebalanceDTO{
    private BigDecimal amount;
}
