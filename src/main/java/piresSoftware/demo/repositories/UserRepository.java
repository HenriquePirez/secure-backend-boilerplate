package piresSoftware.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import piresSoftware.demo.domain.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);

}
