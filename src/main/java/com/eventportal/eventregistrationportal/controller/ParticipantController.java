package com.eventportal.eventregistrationportal.controller;

import com.eventportal.eventregistrationportal.entity.Event;
import com.eventportal.eventregistrationportal.entity.Participant;
import com.eventportal.eventregistrationportal.entity.Student;
import com.eventportal.eventregistrationportal.repository.EventRepository;
import com.eventportal.eventregistrationportal.service.ParticipantService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/participant")
public class ParticipantController {


    private final ParticipantService participantService;
    private final EventRepository eventRepository;

    public ParticipantController(
            ParticipantService participantService,
            EventRepository eventRepository) {

        this.participantService = participantService;
        this.eventRepository = eventRepository;
    }

    @PostMapping("/save/{eventId}")
    public String saveParticipant(
            @PathVariable Integer eventId,
            @ModelAttribute Participant participant,
            HttpSession session) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if(student == null) {
            return "redirect:/student/login";
        }

        Event event =
                eventRepository.findById(eventId)
                        .orElse(null);

        if(event == null) {
            return "redirect:/events/home";
        }

        if(event.getAvailableSeats() <= 0) {
            return "redirect:/events/home";
        }

        participant.setStudent(student);

        participant.setEvent(event);

        participantService.saveParticipant(
                participant
        );

        event.setAvailableSeats(
                event.getAvailableSeats() - 1
        );

        eventRepository.save(event);

        return "redirect:/events/home";
    }


}
