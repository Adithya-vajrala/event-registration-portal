package com.eventportal.eventregistrationportal.service;

import com.eventportal.eventregistrationportal.entity.Event;

import java.util.List;

public interface EventService {

    Event saveEvent(Event event);

    List<Event> getAllEvents();

    Event getEventById(Integer id);
}