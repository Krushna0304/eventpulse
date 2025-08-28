package com.krunity.eventpulse.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    private String eventName;
    private String description;
    private LocalDate eventDate;
    private String location;

    @ManyToOne
    @JoinColumn(name = "coordinator_id", nullable = false)
    private EventCoordinator coordinator;
}
