package com.krunity.eventpulse.repository;

import com.krunity.eventpulse.entity.RegisterEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRegistrationRepository extends JpaRepository<RegisterEntry,Long> {
}
