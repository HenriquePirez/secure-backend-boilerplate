package piresSoftware.demo.auth;

import org.springframework.security.core.context.SecurityContextHolder;

import piresSoftware.demo.domain.User;

public class SecurityUtils {
    public static User getLoggedUser() {
        // Lógica para pegar o User autenticado no SecurityContextHolder
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
