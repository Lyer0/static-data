package micro.account.data.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CustomerDTO {
    private Long id;
    private String cif;
    private String name;
    private String email;
    private String address;

    public CustomerDTO(String cif, String name) {
        this.cif = cif;
        this.name = name;
    }
}

