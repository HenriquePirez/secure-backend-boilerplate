package piresSoftware.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import piresSoftware.demo.repositories.UserRepository;

@Service
public class AuthorizationService implements UserDetailsService {

    @Autowired
    UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // O Spring Security chama esse método automaticamente no momento do login
        // 'username' aqui será o e-mail que o usuário digitou no Swagger
        UserDetails user = repository.findByEmail(username);
        
        if (user == null) {
            throw new UsernameNotFoundException("Usuário não encontrado: " + username);
        }
        
        return user;
    }
}
