package ma.cloud.client.controllers;

import ma.cloud.client.entities.Client;
import ma.cloud.client.repositories.ClientRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClientController {
    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping("/clients")
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @GetMapping("/client/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return clientRepository.findById(id).orElseThrow(() -> new Exception("Client non trouvé"));
    }

    @GetMapping("/clients/{id}")
    public Client findClientById(@PathVariable Long id) throws Exception {
        return clientRepository.findById(id).orElseThrow(() -> new Exception("Client non trouvé"));
    }
}
