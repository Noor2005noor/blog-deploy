package com.JPA1.JPA_BLOG.enity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class User {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String email;
        private Long phone;
        private String password;

        @OneToMany(mappedBy ="users")

        private Set<Post> posts=new HashSet<>();


        User(String password){
            this.password = password;
        };
        public User(Long id, String name, String email, Long phone, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
            this.password = password;
        }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public User() {
        // required by JPA
    }
}
