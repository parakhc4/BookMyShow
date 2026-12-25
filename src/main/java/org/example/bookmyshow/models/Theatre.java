package org.example.bookmyshow.models;


import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Theatre extends BaseModel{
    private String name;
    // Theatere M:1 Region
    @ManyToOne
    private Region region;
    @OneToMany(mappedBy = "theatre")
    private List<Screen> screens;
}
