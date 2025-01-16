package ch.supsi.webapp.request;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class Request {
    private int id;
    private String fieldName;
    private String value;

}

