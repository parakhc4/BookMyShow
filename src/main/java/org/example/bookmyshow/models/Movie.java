package org.example.bookmyshow.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.example.bookmyshow.enums.Features;

import java.util.List;

@Getter
@Setter
@Entity
public class Movie extends BaseModel {

    private String name;
    private Integer rating;
    private List<Features> features;
}
