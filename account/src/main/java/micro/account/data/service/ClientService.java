package micro.account.data.service;

import lombok.RequiredArgsConstructor;
import micro.account.data.dto.CustomerDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ClientService {

        private final RestClient restClient;

        public CustomerDTO getCustomer(String cif) {
            try {
                return restClient.get()
                        .uri("/customers/{cif}", cif)
                        .retrieve()
                        .body(CustomerDTO.class);
            } catch (HttpClientErrorException.NotFound e) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer " + cif + " not found");
            }
        }

}
