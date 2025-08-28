package com.krunity.eventpulse.controller;

import com.krunity.eventpulse.entity.Event;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class ParticipantController {

    @PostMapping("/register")
    public ResponseEntity<String> registerEvent()
    {
        return ResponseEntity.ok("Register for Event Successfully");
    }
}
