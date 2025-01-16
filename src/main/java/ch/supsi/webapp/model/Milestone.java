package ch.supsi.webapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sun.jdi.BooleanType;
import jdk.jfr.BooleanFlag;
import lombok.*;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @EqualsAndHashCode(of = {"id"}) @ToString
@Entity

public class Milestone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date due_date;

    private Date creation_date;

    @BooleanFlag
    private Boolean status;

    @ManyToOne
    private User author;

    @OneToMany
    private List<Ticket> tickets = new ArrayList<>();


}
