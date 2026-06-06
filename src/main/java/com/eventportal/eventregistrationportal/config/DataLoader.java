package com.eventportal.eventregistrationportal.config;

import com.eventportal.eventregistrationportal.entity.Event;
import com.eventportal.eventregistrationportal.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(EventRepository repository) {
        return args -> {

            if (repository.count() == 0) {

                Event event = new Event();

                event.setEventName("Java Workshop");
                event.setDescription("Spring Boot Training");
                event.setVenue("Seminar Hall");
                event.setEventDate(java.time.LocalDate.now());
                event.setTotalSeats(100);
                event.setAvailableSeats(100);

                repository.save(event);
            }
        };
    }
}