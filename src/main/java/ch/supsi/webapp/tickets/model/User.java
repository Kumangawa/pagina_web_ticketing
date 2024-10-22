package ch.supsi.webapp.tickets.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor @NoArgsConstructor @EqualsAndHashCode(of = {"username"}) @ToString
@Entity
public class User {

    @Id
    private String username;

    private String firstName;
    private String lastName;
    public User(String username) {
        this.username = username;
    }
}

