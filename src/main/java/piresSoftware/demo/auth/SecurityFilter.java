package piresSoftware.demo.auth;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import piresSoftware.demo.repositories.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component // Diz ao Spring para gerenciar esta classe como um componente automático
public class SecurityFilter extends OncePerRequestFilter { // Garante que o filtro rode uma vez por requisição

    @Autowired
    TokenService tokenService;

    @Autowired
    UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. Tenta recuperar o token que vem no cabeçalho "Authorization"
        var token = this.recoverToken(request);

        if(token != null){
            // 2. Valida o token e extrai o e-mail (subject) do usuário
            var login = tokenService.validateToken(token);
            
            // 3. Busca o usuário no banco de dados para confirmar que ele ainda existe
            UserDetails user = userRepository.findByEmail(login);

            if (user != null) {
                // 4. Cria um objeto de autenticação que o Spring Security entende
                var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                
                // 5. Salva essa autenticação no "Contexto" do Spring. 
                // A partir daqui, o Spring considera que o usuário está LOGADO.
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        
        // 6. Continua o fluxo da requisição (vai para o próximo filtro ou para o Controller)
        filterChain.doFilter(request, response);
    }

    private String recoverToken(HttpServletRequest request){
        var authHeader = request.getHeader("Authorization");
        if(authHeader == null) return null;
        // O token sempre vem como "Bearer eyJhbG...", então removemos o prefixo "Bearer "
        return authHeader.replace("Bearer ", "");
    }
}