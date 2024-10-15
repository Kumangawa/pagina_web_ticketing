package ch.supsi.webapp.tickets.repository;

import ch.supsi.webapp.tickets.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
}

