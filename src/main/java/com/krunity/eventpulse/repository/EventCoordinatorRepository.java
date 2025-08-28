package com.krunity.eventpulse.repository;


import com.krunity.eventpulse.entity.EventCoordinator;
import com.krunity.eventpulse.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventCoordinatorRepository extends JpaRepository<EventCoordinator,Long> {
    Optional<EventCoordinator> findByUser(User user);
}
