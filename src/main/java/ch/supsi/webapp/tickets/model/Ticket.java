package ch.supsi.webapp.tickets.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor @NoArgsConstructor @EqualsAndHashCode(of = {"id"}) @ToString
@Entity
public class Ticket {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    @Column(columnDefinition ="TEXT")
    private String description;

    @ManyToOne
    private User author;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Temporal(TemporalType.TIMESTAMP)
    private final Date creationDate = new Date();

}

