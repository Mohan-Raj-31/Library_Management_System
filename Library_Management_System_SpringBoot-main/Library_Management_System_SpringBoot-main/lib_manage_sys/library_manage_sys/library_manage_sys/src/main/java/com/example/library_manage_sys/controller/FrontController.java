package com.example.library_manage_sys.controller;

import com.example.library_manage_sys.model.Book;
import com.example.library_manage_sys.model.User;
import com.example.library_manage_sys.repository.UserRepository;
import com.example.library_manage_sys.service.FrontService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.authority.AuthorityUtils;

import org.springframework.web.bind.annotation.GetMapping;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.util.Date;
import java.util.Set;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500","http://localhost:63342"})
public class FrontController {

    @Autowired
    FrontService frontService;


    @GetMapping("book/all")
    public ResponseEntity<List<Book>> getallbook() {
        return ResponseEntity.ok(frontService.getallbook());
    }



    @GetMapping("book/searchbybookname")
    public List<Book> searchbookbyname(@RequestParam String name)
    {
        return frontService.searchbookbyname(name);
    }


    @GetMapping("book/count-user")
    public int usercount()
    {
        return frontService.usercount();
    }


    @GetMapping ("book/count-book")
    public int bookcount()
    {
        return frontService.bookcount();
    }

    @GetMapping("book/count-borrow")
    public int borrowcount(){
        return frontService.borrowcount();
    }

    @PostMapping("auth/register")
    public String register(@RequestParam String name,
                           @RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String email,
                           @RequestParam String contactno,
                           @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date dob) {




       return frontService.register(name,username,password,email,contactno,dob);

    }





}
