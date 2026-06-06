package com.eventportal.eventregistrationportal.repository;

import com.eventportal.eventregistrationportal.entity.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParticipantRepository
        extends JpaRepository<Participant, Integer> {


    List<Participant> findAll();

    List<Participant> findByStudentStudentId(
            Integer studentId
    );


}
