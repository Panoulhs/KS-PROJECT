package gr.hua.dit.citygov.repository;

import gr.hua.dit.citygov.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Χρειάζεται από το login (Area 2)
    Optional<User> findByUsername(String username);
}
