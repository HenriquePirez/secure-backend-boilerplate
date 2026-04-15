package piresSoftware.demo.auth;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import piresSoftware.demo.domain.User;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service // Indica que esta classe é um serviço de lógica de negócio
public class TokenService {

    // Puxa a chave secreta definida no seu application.properties
    @Value("${api.security.token.secret}")
    private String secret;

    /**
     * Gera o token JWT para o usuário recém-logado.
     */
    public String generateToken(User user) {
        try {
            // Define o algoritmo de criptografia e a chave secreta
            Algorithm algorithm = Algorithm.HMAC256(secret);

            return JWT.create()
                    .withIssuer("auth-api") // Identifica quem gerou o token (sua app)
                    .withSubject(user.getEmail()) // Guarda o e-mail do usuário dentro do token
                    .withExpiresAt(genExpirationDate()) // Define o tempo de validade
                    .sign(algorithm); // Assina digitalmente o token
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Erro ao gerar token", exception);
        }
    }

    /**
     * Descriptografa o token e retorna o e-mail do usuário se ele for válido.
     */
    public String validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer("auth-api")
                    .build()
                    .verify(token) // Verifica a assinatura e a validade
                    .getSubject(); // Extrai o e-mail do usuário
        } catch (JWTVerificationException exception) {
            // Se o token estiver expirado ou a assinatura estiver errada, retorna vazio
            return "";
        }
    }

    /**
     * Define que o token expira em 2 horas.
     */
    private Instant genExpirationDate() {
        // Pega o horário atual, soma 2 horas e ajusta para o fuso horário de Brasília (-03:00)
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }
}