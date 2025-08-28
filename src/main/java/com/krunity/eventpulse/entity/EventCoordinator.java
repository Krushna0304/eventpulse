package com.krunity.eventpulse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "event_coordinators")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EventCoordinator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long coordinatorId;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String responsibility;
}
