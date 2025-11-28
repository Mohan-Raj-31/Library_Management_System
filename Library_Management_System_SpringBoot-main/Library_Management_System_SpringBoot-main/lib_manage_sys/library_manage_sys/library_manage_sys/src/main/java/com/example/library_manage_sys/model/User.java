package com.example.library_manage_sys.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int reg_id;
    private String name;
    @Column(unique = true, nullable = false)
    private String username;
    private String password;
    private String role;
    private String email;
    private String contactno ;
    private Date dob;
    public User(){

    }


}
