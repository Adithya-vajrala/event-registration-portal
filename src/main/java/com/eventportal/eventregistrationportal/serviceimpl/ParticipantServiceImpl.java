package com.eventportal.eventregistrationportal.serviceimpl;

import com.eventportal.eventregistrationportal.entity.Participant;
import com.eventportal.eventregistrationportal.repository.ParticipantRepository;
import com.eventportal.eventregistrationportal.service.ParticipantService;
import org.springframework.stereotype.Service;

@Service
public class ParticipantServiceImpl implements ParticipantService {

    private final ParticipantRepository participantRepository;

    public ParticipantServiceImpl(
            ParticipantRepository participantRepository) {
        this.participantRepository = participantRepository;
    }

    @Override
    public Participant saveParticipant(
            Participant participant) {

        return participantRepository.save(participant);
    }
}