package piresSoftware.demo.service;

import org.springframework.stereotype.Service;

import piresSoftware.demo.auth.SecurityUtils;
import piresSoftware.demo.domain.Client;
import piresSoftware.demo.domain.User;
import piresSoftware.demo.dto.ClientDTO;
import piresSoftware.demo.repositories.ClientRepository;

@Service
public class ClientService {

    private ClientRepository clientRepository;

    public Client saveClient(ClientDTO dto) {
        User currentUser = SecurityUtils.getLoggedUser();
        
        Client client = new Client();
        client.setName(dto.name());
        client.setCpfCnpj(dto.cpfCnpj()); // Exemplo fixo, ajuste conforme necessário
        client.setOwner(currentUser); // Vincula ao usuário atual
        return clientRepository.save(client);
    }
}
