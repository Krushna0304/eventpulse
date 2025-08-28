package com.krunity.eventpulse.controller;

import com.krunity.eventpulse.entity.Role;
import com.krunity.eventpulse.entity.UserRole;
import com.krunity.eventpulse.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @PostMapping("/create-role")
    public ResponseEntity<?> createUserRole(@RequestBody Role role)
    {
        try{
            userService.createRole(role);
             return ResponseEntity.ok("Role Created Successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
