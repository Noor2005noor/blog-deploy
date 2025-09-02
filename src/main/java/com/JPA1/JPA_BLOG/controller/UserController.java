package com.JPA1.JPA_BLOG.controller;

import com.JPA1.JPA_BLOG.enity.User;
import com.JPA1.JPA_BLOG.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;
    @GetMapping
    public ResponseEntity<List<User>> getAllUser()
    {  List<User> users=new ArrayList<>(userService.getAllUser());
        return ResponseEntity.ok(users);
    }
    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.register(user);
    }
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user){
        User us=userService.addUser(user);
        return ResponseEntity.status(300).body(us);
    }
//    @GetMapping
//    public ResponseEntity<Optional<User>> getUserById(@PathVariable Long id){
//       Optional<User> us= userService.getUserById(id);
//       return ResponseEntity.ok(us);
//    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUser(@PathVariable Long id, @RequestBody User user)
    {

        userService.updateUser(id,user);
        return ResponseEntity.ok().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}
