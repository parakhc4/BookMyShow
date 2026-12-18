package org.example.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;
import org.example.bookmyshow.enums.SeatStatus;

@Getter
@Setter
public class Seat extends BaseModel{
    private String number;
    private SeatType seatType;
    private Integer row;
    private Integer column;
    private Screen screen;
    private SeatStatus status;
}
