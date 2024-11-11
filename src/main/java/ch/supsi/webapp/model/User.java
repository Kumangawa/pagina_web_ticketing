package ch.supsi.webapp.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor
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
