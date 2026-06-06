package com.eventportal.eventregistrationportal.serviceimpl;

import com.eventportal.eventregistrationportal.entity.Event;
import com.eventportal.eventregistrationportal.repository.EventRepository;
import com.eventportal.eventregistrationportal.service.EventService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    @Override
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
    @Override
    public Event getEventById(Integer id) {
        return eventRepository.findById(id).orElse(null);
    }
}