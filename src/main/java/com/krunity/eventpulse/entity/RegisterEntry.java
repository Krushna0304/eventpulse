package com.krunity.eventpulse.entity;

import jakarta.persistence.*;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Builder
public class RegisterEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long registerId;

    private Event event;

    @JoinColumn
    private User user;

    private LocalDateTime registrationTime;
}
