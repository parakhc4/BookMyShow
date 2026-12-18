package org.example.bookmyshow.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.*;

@Getter
@Setter

//LESSON
// For Basemodel we don't want to explicitly create a DB table
@MappedSuperclass
public class BaseModel {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    //LESSON
    // So this is required to indicate to springboot that this table is being used for the creation timestamp
    // This is auto filled
    @CreationTimestamp
    private Date createdAt;

    //LESSON
    // So this is required to indicate to springboot that this table is being used for the updation timestamp
    // This is auto filled
    @UpdateTimestamp
    private Date updatedAt;
}
