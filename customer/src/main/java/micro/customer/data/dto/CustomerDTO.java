package micro.customer.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerDTO {
    private String cif;
    private String name;
    private String email;
    private String address;
}
