package org.example.bookmyshow.repositories;

import org.example.bookmyshow.models.Region;
import org.springframework.data.jpa.repository.JpaRepository;

// Lesson : You use JpaRepository then in <> you first put it's Model (Regio
//  and then put the Data type of it's ID!!! That's long
    public interface RegionRepository extends JpaRepository<Region,Long>{
        // Lesson : You use JpaRepository then in <> you first put it's Model (Regio
        //  and then put the Data type of it's ID!!! That's long
    }
