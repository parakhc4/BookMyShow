package org.example.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.bookmyshow.enums.BookingStatus;

import java.util.List;

@Getter
@Setter
@Entity
public class Booking extends BaseModel{
     // LESSON : Cardinality
    // Booking M:1 User
    @ManyToOne
    private User user;

    @ManyToOne
    private Show show;

    @OneToMany(mappedBy = "booking")
    private List<ShowSeat> showSeats;

    private Double amount;

    @OneToMany(mappedBy="booking")
    private List<Payment> payments;

    // LESSON : @Enumerated annotation for enums
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
}
