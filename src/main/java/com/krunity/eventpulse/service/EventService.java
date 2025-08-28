package com.krunity.eventpulse.service;

import com.krunity.eventpulse.entity.Event;
import com.krunity.eventpulse.entity.EventCoordinator;
import com.krunity.eventpulse.entity.RegisterEntry;
import com.krunity.eventpulse.entity.User;
import com.krunity.eventpulse.repository.EventCoordinatorRepository;
import com.krunity.eventpulse.repository.EventRegistrationRepository;
import com.krunity.eventpulse.repository.EventRepository;
import com.krunity.eventpulse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class EventService {

    @Autowired
    private EventCoordinatorRepository eventCoordinatorRepository;
    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private EventRegistrationRepository eventRegistrationRepository;

    @Autowired
    private UserRepository userRepository;

    public void saveEvent(Event event) throws RuntimeException {
        try{
            //Check is Profile Complete
            String email = "KrushnaSalbande2004@gmail.com";
            Optional<User> user = userRepository.findByEmail(email);
            Optional<EventCoordinator> eventCoordinator = eventCoordinatorRepository.findByUser(user.get());
            if(eventCoordinator.isPresent())
            {
                event.setCoordinator(eventCoordinator.get());
                eventRepository.save(event);
            }
        }
        catch (Exception e)
        {
            throw new RuntimeException();
        }
    }

    public void registerEvent()
    {
        RegisterEntry entry = new RegisterEntry();
        entry.Builder.set
        eventRegistrationRepository.save(entry);
    }
}
