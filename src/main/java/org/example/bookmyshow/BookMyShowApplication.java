package org.example.bookmyshow;

import org.example.bookmyshow.models.Movie;
import org.example.bookmyshow.models.Region;
import org.example.bookmyshow.models.Screen;
import org.example.bookmyshow.models.Theatre;
import org.example.bookmyshow.repositories.MovieRepository;
import org.example.bookmyshow.repositories.RegionRepository;
import org.example.bookmyshow.repositories.ScreenRepository;
import org.example.bookmyshow.repositories.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookMyShowApplication implements CommandLineRunner {
    // LESSON : CommandLineRunner is a Spring Boot functional interface used to execute custom code immediately after the Spring application context is fully initialized.
    //  Because the standard main() method is static and runs outside the Spring container, CommandLineRunner gives you a startup hook where you can safely inject and use Spring beans (such as repositories or services).



    // LESSON : Now, since we have used @Repository in screenrepo etc,
    //  springboot is managing it's 'Bean' or the object creation etc.
    //  using autowired helps SpringBoot know not to create but reuse
    @Autowired
    ScreenRepository screenRepository;

    @Autowired
    RegionRepository regionRepository;

    @Autowired
    TheatreRepository theatreRepository;

    @Autowired
    MovieRepository movieRepository;

    public static void main(String[] args) {
        SpringApplication.run(BookMyShowApplication.class, args);
    }

    // LESSON CommandLineRunner makes this run function.
    //  The run() method in Spring Boot’s CommandLineRunner
    //  interface is a callback method that automatically
    //  executes code immediately after the Spring application
    //  context is fully loaded, right before the application
    //  finishes starting up.
    @Override
    public void run(String... args) throws Exception {
        Region region = new Region();
        region.setName("Bangalore");
        regionRepository.save(region);

        Region region2 = new Region();
        region2.setName("Bhopal");
        regionRepository.save(region2);

        Theatre theatre = new Theatre();
        theatre.setName("INOX Aura mall");
        theatre.setRegion(region2);

        Theatre theatre2 = new Theatre();
        theatre2.setName("INOX Centro");
        theatre2.setRegion(region);

        Theatre theatre3 = new Theatre();
        theatre3.setName("DDR Kolar");
        theatre3.setRegion(region2);

        Theatre theatre4 = new Theatre();
        theatre4.setName("INOX whitefield");
        theatre4.setRegion(region);

        theatreRepository.save(theatre);
        theatreRepository.save(theatre2);
        theatreRepository.save(theatre3);
        theatreRepository.save(theatre4);


        Screen screen1A = new Screen();
        screen1A.setName("1A");
        screen1A.setTheatre(theatre);
        screenRepository.save(screen1A);

        Screen screen2A = new Screen();
        screen2A.setName("2A");
        screen2A.setTheatre(theatre);
        screenRepository.save(screen2A);

        Screen screen1B = new Screen();
        screen1B.setName("1B");
        screen1B.setTheatre(theatre);
        screenRepository.save(screen1B);

        Screen screen2B = new Screen();
        screen2B.setName("2B");
        screen2B.setTheatre(theatre);
        screenRepository.save(screen2B);

        Movie movie1 = new Movie();
        movie1.setName("Drishyam");
        movieRepository.save(movie1);

        screenRepository.findAll();

    }
}
