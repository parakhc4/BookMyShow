package org.example.bookmyshow.models;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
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

    @ManyToOne
    private Booking booking;
    @Enumerated(EnumType.STRING)
    private PaymentMode mode;
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;
    private Date date;

}
