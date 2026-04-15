package piresSoftware.demo.repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import piresSoftware.demo.domain.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    
    // Busca todos os clientes apenas do usuário logado
    List<Client> findAllByOwnerId(Long userId);

    // Busca um cliente específico por ID, mas garante que ele pertence ao usuário
    Optional<Client> findByIdAndOwnerId(Long id, Long userId);
}
