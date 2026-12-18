package org.example.bookmyshow.models;

import lombok.*;

import java.util.*;

@Getter
@Setter

@Entity
public class BaseModel {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;
    private Date createdAt;
}
