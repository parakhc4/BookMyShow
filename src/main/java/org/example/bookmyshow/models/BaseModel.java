package org.example.bookmyshow.models;

import lombok.*;

import java.util.*;

@Getter
@Setter

@Entity
public class BaseModel {
    private Long id;
    private Date createdAt;
}
