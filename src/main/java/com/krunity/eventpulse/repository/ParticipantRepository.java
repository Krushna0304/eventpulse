package com.krunity.eventpulse.repository;

import com.krunity.eventpulse.entity.Participant;
import com.krunity.eventpulse.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface ParticipantRepository extends JpaRepository<Participant,Long> {
    Optional<Participant> findByUser(User user);
}
