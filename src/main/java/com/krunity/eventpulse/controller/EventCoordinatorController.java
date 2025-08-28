package com.krunity.eventpulse.controller;

import com.krunity.eventpulse.entity.Event;
import com.krunity.eventpulse.entity.EventCoordinator;
import com.krunity.eventpulse.service.EventService;
import com.krunity.eventpulse.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/coordinator")
public class EventCoordinatorController {

    @Autowired
    private EventService eventService;

    @Autowired
    private UserService userService;

    @PostMapping("/create-event")
    public ResponseEntity<String> createEvent(@RequestBody Event event)
    {
        try{
            eventService.saveEvent(event);
            return ResponseEntity.ok("Event Created Successfully");
        } catch (Exception e) {
            return ResponseEntity.ok("Unauthorized assess");
        }
    }

    @PostMapping("/update-profile")
    public ResponseEntity<String> updateProfile(@RequestBody EventCoordinator eventCoordinator)
    {
        try{
                userService.UpdateEventCoordinatorProfile(eventCoordinator);
                return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
