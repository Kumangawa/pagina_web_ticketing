package ch.supsi.webapp.tickets.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor @NoArgsConstructor @EqualsAndHashCode(of = {"id"}) @ToString
@Entity
public class Ticket {

    @Id
    private int id;

    private String title;

    @Column(columnDefinition ="TEXT")
    private String description;

    private String author;

    private Status status;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "username", referencedColumnName = "username")
    private User user;

    @Temporal(TemporalType.TIMESTAMP)
    private final Date creationDate = new Date();
}

