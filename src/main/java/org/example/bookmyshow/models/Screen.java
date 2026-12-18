package org.example.bookmyshow.models;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.example.bookmyshow.enums.Features;

import java.util.List;

@Getter
@Setter
@Entity
public class Screen extends BaseModel{
    private String name;
    private List<Seat> seats;
    private List<Show> shows;
    private List<Features> features;
}
