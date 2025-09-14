package net.engineeringdigest.journalApp.controller;


import net.engineeringdigest.journalApp.Service.UserService;
import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserEntryRepository userEntryRepository;



    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){
       Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
       String username=authentication.getName();
       User userInDB= userService.findByUserName(username);
           userInDB.setUsername(user.getUsername());
           userInDB.setPassword(user.getPassword());
           userService.SaveNewUser(userInDB);
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @DeleteMapping
    public ResponseEntity<?> deleteByUserId(@RequestBody User user){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        userEntryRepository.deleteByUsername(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);


    }

}
