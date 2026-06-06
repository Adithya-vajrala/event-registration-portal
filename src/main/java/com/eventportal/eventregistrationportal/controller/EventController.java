package com.eventportal.eventregistrationportal.controller;

import com.eventportal.eventregistrationportal.entity.Event;
import com.eventportal.eventregistrationportal.entity.Student;
import com.eventportal.eventregistrationportal.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/events")
public class EventController {


    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public Event saveEvent(@RequestBody Event event) {
        return eventService.saveEvent(event);
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/home")
    public String home(
            Model model,
            HttpSession session) {

        Student student =
                (Student) session.getAttribute(
                        "loggedInStudent"
                );

        if(student == null) {
            return "redirect:/student/login";
        }

        model.addAttribute(
                "events",
                eventService.getAllEvents()
        );

        model.addAttribute(
                "studentName",
                student.getStudentName()
        );

        return "index";
    }

    @GetMapping("/register/{id}")
    public String showRegistrationForm(
            @PathVariable Integer id,
            Model model) {

        Event event =
                eventService.getEventById(id);

        model.addAttribute(
                "event",
                event
        );

        return "register";
    }


}
