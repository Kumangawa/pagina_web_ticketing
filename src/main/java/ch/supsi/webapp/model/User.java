package ch.supsi.webapp.model;

import jakarta.persistence.*;
import lombok.*;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
public class User {

    @Id
    private String username;

    private String password;
    private String firstName;
    private String lastName;


    @ManyToOne
    Role role;
    public User(String username) {
        this.username = username;
    }

}
