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
    // LESSON : If a particular field is not allowed to be a column name, just use @Column(name = "")
    @Column(name="seat_row")
    private Integer row;
    @Column(name="seat_col")
    private Integer column;

    @ManyToOne
    private Screen screen;
    @Enumerated(EnumType.STRING)
    private SeatStatus status;
}
