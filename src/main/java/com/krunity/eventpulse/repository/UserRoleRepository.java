package com.krunity.eventpulse.repository;

import com.krunity.eventpulse.entity.User;
import com.krunity.eventpulse.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRoleRepository extends JpaRepository<UserRole,Long> {
     Optional<UserRole> findByUser(User user);

}
