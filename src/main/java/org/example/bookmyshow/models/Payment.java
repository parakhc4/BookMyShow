package org.example.bookmyshow.models;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.example.bookmyshow.enums.PaymentMode;
import org.example.bookmyshow.enums.PaymentStatus;

import java.util.Date;

@Getter
@Setter
@Entity
public class Payment extends BaseModel{
    private Double amount;
    private Booking booking;
    private PaymentMode mode;
    private PaymentStatus status;
    private Date date;

}
