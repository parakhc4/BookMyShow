package org.example.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import org.example.bookmyshow.enums.SeatStatus;

@Getter
@Setter
@Entity
public class ShowSeat extends BaseModel{

    // ShowSeat M:1 Show
    @ManyToOne
    private Show show;
    @ManyToOne
    private Seat seat;
    @Enumerated(EnumType.STRING)
    private SeatStatus status;
    @ManyToOne
    private Booking booking;

}