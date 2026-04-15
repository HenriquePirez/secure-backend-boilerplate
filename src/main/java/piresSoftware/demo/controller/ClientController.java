package piresSoftware.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import piresSoftware.demo.domain.Client;
import piresSoftware.demo.domain.User;
import piresSoftware.demo.dto.ClientRequestDTO;
import piresSoftware.demo.repositories.ClientRepository;

@RestController
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientRepository clientRepository;

    @PostMapping
    public ResponseEntity createClient(@RequestBody @Valid ClientRequestDTO data) {
        // Pega o usuário que está autenticado no momento (via Token)
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        Client newClient = new Client(data.name(), data.cpfCnpj(), currentUser);
        clientRepository.save(newClient);
        
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity getAllClientsByUser() {
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        // Busca apenas os clientes onde o user_id é igual ao id do usuário logado
        var clients = clientRepository.findAllByOwnerId(currentUser.getId());
        
        return ResponseEntity.ok(clients);
    }
}