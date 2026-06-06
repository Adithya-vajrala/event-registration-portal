package com.eventportal.eventregistrationportal.controller;

import com.eventportal.eventregistrationportal.entity.Event;
import com.eventportal.eventregistrationportal.repository.EventRepository;
import com.eventportal.eventregistrationportal.repository.ParticipantRepository;
import com.eventportal.eventregistrationportal.service.EventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AdminController {


    private final EventService eventService;
    private final EventRepository eventRepository;
    private final ParticipantRepository participantRepository;

    public AdminController(
            EventService eventService,
            EventRepository eventRepository,
            ParticipantRepository participantRepository) {

        this.eventService = eventService;
        this.eventRepository = eventRepository;
        this.participantRepository = participantRepository;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        model.addAttribute(
                "totalEvents",
                eventRepository.count()
        );

        model.addAttribute(
                "totalParticipants",
                participantRepository.count()
        );

        model.addAttribute(
                "events",
                eventService.getAllEvents()
        );

        model.addAttribute(
                "participants",
                participantRepository.findAll()
        );

        int totalAvailableSeats =
                eventService.getAllEvents()
                        .stream()
                        .mapToInt(Event::getAvailableSeats)
                        .sum();

        model.addAttribute(
                "totalAvailableSeats",
                totalAvailableSeats
        );

        return "dashboard";
    }

    @GetMapping("/admin/add-event")
    public String showAddEventForm(Model model) {

        model.addAttribute(
                "event",
                new Event()
        );

        return "add-event";
    }

    @PostMapping("/admin/save-event")
    public String saveEvent(
            @ModelAttribute Event event) {

        event.setAvailableSeats(
                event.getTotalSeats()
        );

        eventService.saveEvent(event);

        return "redirect:/admin/dashboard";
    }


}
