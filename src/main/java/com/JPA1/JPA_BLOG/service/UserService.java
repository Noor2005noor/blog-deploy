package com.JPA1.JPA_BLOG.service;

import com.JPA1.JPA_BLOG.enity.User;
import com.JPA1.JPA_BLOG.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    public List getAllUser() {
        return userRepo.findAll();
    }

    public User addUser(User user) {
        return userRepo.save(user);
    }

    public void updateUser(Long id, User user) {
        Optional<User> us=userRepo.findById(id);
        if(us.isPresent()){
          User user1=us.get();
          user1.setName(user.getName());
          user1.setEmail(user.getEmail());
          user1.setPhone(user.getPhone());
          userRepo.save(user1);
        }
    }

//    public Optional<User> getUserById(Long id) {
//        return userRepo.findById(id);
//    }

    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    public User register(User user){

        user.setPassword(encoder.encode(user.getPassword()));
      return userRepo.save(user);
    }
}
