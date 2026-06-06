package com.eventportal.eventregistrationportal.repository;

import com.eventportal.eventregistrationportal.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository
        extends JpaRepository<Event,Integer> {
}