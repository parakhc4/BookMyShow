package org.example.bookmyshow.models;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.bookmyshow.enums.Features;

import java.util.List;

@Getter
@Setter
@Entity
public class Screen extends BaseModel{
    private String name;

    @OneToMany
    private List<Seat> seats;
    @OneToMany
    private List<Show> shows;
    @Enumerated(EnumType.STRING)
    @ElementCollection
    private List<Features> features;
}
