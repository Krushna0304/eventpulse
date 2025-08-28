package com.krunity.eventpulse.service;

import com.krunity.eventpulse.entity.EventCoordinator;
import com.krunity.eventpulse.entity.Role;
import com.krunity.eventpulse.entity.User;
import com.krunity.eventpulse.entity.UserRole;
import com.krunity.eventpulse.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private EventCoordinatorRepository eventCoordinatorRepository;

    @Autowired
    PasswordEncoder bCryptPasswordEncoder;

    public final String  defaultUser = "user";

    @Transactional
    public void saveUser(User user)
    {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        saveUserRole(user.getEmail(),defaultUser);
    }

    @Transactional(readOnly = true)
    public boolean loginUser(User user)
    {
        try{
            Optional<User> userDb = userRepository.findByEmail(user.getEmail());
            return userDb.get().getPassword() == bCryptPasswordEncoder.encode(user.getPassword());
        }
        catch (Exception e)
        {
            return false;
        }
    }

    public void createRole(Role role)
    {
            try{
                roleRepository.save(role);
            }
            catch (Exception e)
            {
                throw new RuntimeException(e);
            }
    }

    @Transactional
    public void saveUserRole(String userEmail,String roleName)
    {
        try{
            Optional<Role> role =  roleRepository.findByRoleName(roleName);
            Optional<User> user = userRepository.findByEmail(userEmail);
            UserRole userRole = new UserRole();
            userRole.setUser(user.get());
            userRole.setRole(role.get());
            userRoleRepository.save(userRole);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @Transactional
    public void UpdateEventCoordinatorProfile(EventCoordinator eventCoordinator)
    {
        String userEmail = "KrushnaSalbande2004@gmail.com";
        Optional<User> user = userRepository.findByEmail(userEmail);

        if(user.isPresent())
        {
            Optional<EventCoordinator> existingCoordinatorOpt = eventCoordinatorRepository.findByUser(user.get());

            if(existingCoordinatorOpt.isPresent())
            {
                EventCoordinator existingCoordinator = existingCoordinatorOpt.get();
                existingCoordinator.setResponsibility(eventCoordinator.getResponsibility());
                eventCoordinatorRepository.save(existingCoordinator);
            }
            else
            {
                //otherwise save a new
                eventCoordinator.setUser(user.get());
                eventCoordinatorRepository.save(eventCoordinator);
            }
        }
    }
}
