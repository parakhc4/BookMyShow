package org.example.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.bookmyshow.enums.SeatStatus;

@Getter
@Setter
@Entity
public class Seat extends BaseModel{
    private String number;

    @ManyToOne
    private SeatType seatType;
    private Integer row;
    private Integer column;

    @ManyToOne
    private Screen screen;
    @Enumerated(EnumType.STRING)
    private SeatStatus status;
}
