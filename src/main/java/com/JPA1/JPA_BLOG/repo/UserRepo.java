package com.JPA1.JPA_BLOG.repo;

import com.JPA1.JPA_BLOG.enity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long>{
       User findByName(String name);
        }

