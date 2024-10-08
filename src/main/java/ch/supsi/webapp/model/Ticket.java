package ch.supsi.webapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor

public class Ticket {
    private String id;
    private String title;
    private String description;
    private String author;
}
