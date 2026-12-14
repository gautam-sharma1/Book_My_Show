package com.cfs.BookMyShow.entity;

import com.cfs.BookMyShow.enums.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder 
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false,unique = true)
    private String email;
   
    @Column(nullable = false)
  
    @JsonIgnore
    private String password;
    private String phone;
    private LocalDateTime createdAt;


  
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

   
    @PrePersist 
    protected void onCreate(){
        this.createdAt= LocalDateTime.now();
       
        if(this.role == null){
            this.role = Role.USER;
        }
    }
}
