package ch.supsi.webapp.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
@Entity

public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(columnDefinition = "TEXT")
    private String text;

    private Date creation_date;

    @ManyToOne
    private User author;

    @ManyToOne
    private Comment parent;

    @OneToMany(cascade = { CascadeType.REMOVE})
    private List<Comment> replies = new ArrayList<>();

}
