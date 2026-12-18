package org.example.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Show extends BaseModel{
    private Movie movie;
    private Date startTime;
    private Date endTime;

}
