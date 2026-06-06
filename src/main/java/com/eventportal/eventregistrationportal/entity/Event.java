package com.eventportal.eventregistrationportal.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;
import jakarta.persistence.OneToMany;

@Entity
@Data
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer eventId;

    private String eventName;

    private String description;

    private String venue;

    private LocalDate eventDate;

    private Integer totalSeats;

    private Integer availableSeats;

    @OneToMany(mappedBy = "event")
    private List<Participant> participants;
}