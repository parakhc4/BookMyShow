package org.example.bookmyshow;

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

}
