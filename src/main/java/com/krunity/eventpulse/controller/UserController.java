package com.krunity.eventpulse.controller;

import com.krunity.eventpulse.entity.User;
import com.krunity.eventpulse.entity.UserRole;
import com.krunity.eventpulse.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class UserController {

    @Autowired
    private UserService userService;
    @PostMapping("/create-user")
    public ResponseEntity<String> createUser(@RequestBody User user)
    {
        try{
            userService.saveUser(user);
            return ResponseEntity.ok("User Register Successfully!");
        } catch (Exception e) {
            return ResponseEntity.ok("User Register Failed!");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody User user) {
        try{
            if(userService.loginUser(user))
                return ResponseEntity.ok("User Login Successfully!");
            else
                 throw new RuntimeException();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping("/add-role/{userEmail}/{userRole}")
    public ResponseEntity<?> saveUserRole( @PathVariable String userEmail , @PathVariable String userRole)
    {
        try {
            userService.saveUserRole(userEmail,userRole);
            return ResponseEntity.accepted().build();
        } catch (Exception e) {
            return  ResponseEntity.badRequest().build();
        }
    }

}
