package com.example.library_manage_sys.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@AllArgsConstructor
public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int b_id;
    private int book_id;
    private String book;
    private String username;
    private int user_id;
    private LocalDate borrow_date;
    private LocalDate return_date;
    public  Borrow()
    {

    }


}
