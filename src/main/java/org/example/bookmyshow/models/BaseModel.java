package org.example.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.*;

@Getter
@Setter

@MappedSuperclass
public class BaseModel {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    // So this is required to indicate to springboot that this table is being used for the creation timestamp
    // This is auto filled
    @CreationTimestamp
    private Date createdAt;

    // So this is required to indicate to springboot that this table is being used for the updation timestamp
    // This is auto filled
    @UpdateTimestamp
    private Date updatedAt;
}
