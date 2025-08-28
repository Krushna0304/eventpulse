package com.krunity.eventpulse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long roleId;

    @Column(nullable = false, unique = true)
    public String roleName = "user"; // STUDENT, FACULTY, EVENT_COORDINATOR, ADMIN
}
