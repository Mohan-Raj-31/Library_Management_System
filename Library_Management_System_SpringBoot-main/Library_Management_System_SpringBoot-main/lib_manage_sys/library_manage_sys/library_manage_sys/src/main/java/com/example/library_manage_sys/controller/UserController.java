package com.example.library_manage_sys.controller;

import com.example.library_manage_sys.DTO.BorrowedBooksDto;
import com.example.library_manage_sys.model.Book;
import com.example.library_manage_sys.model.Borrow;
import com.example.library_manage_sys.model.User;
import com.example.library_manage_sys.repository.UserRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import com.example.library_manage_sys.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500","http://localhost:63342"})
public class UserController {

    @Autowired
    UserService userService;


    @PostMapping("/user/borrow-book")
    public ResponseEntity<String> borrowbook(@RequestParam int book_id,
                                             Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.borrowbook(book_id, username));
    }

    @PutMapping("/user/return-book")
    public ResponseEntity<String> returnbook(@RequestParam int book_id,
                                             @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date borrow_date,
                                             Authentication authentication) {
        String username = authentication.getName();

        return ResponseEntity.ok(userService.returnbook(book_id,borrow_date, username));
    }

    @GetMapping("/user/borrowed-books")
    public ResponseEntity<List<BorrowedBooksDto>> getBorrowedBooks(Authentication authentication) {
        String username = authentication.getName();

        return ResponseEntity.ok(userService.getBorrowedBooks(username));
    }

    @GetMapping("/user/borrow-count")
    public ResponseEntity<Integer> countborrow(Authentication authentication) {
        String username = authentication.getName();

        return ResponseEntity.ok(userService.getBorrowCount(username));
    }

    @PutMapping("user/update-user")
    public ResponseEntity<String> updateuser(Authentication authentication,
                                             @RequestParam String name,
                                             @RequestParam String username,
                                             @RequestParam String password,
                                             @RequestParam String email,
                                             @RequestParam String contactno,
                                             @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date dob) {
        String uname = authentication.getName();

        userService.updateuser(uname,name,username,password,email,contactno,dob);

        return ResponseEntity.ok("Updated user Successfully");
    }

    @GetMapping("/user/profile")
    public ResponseEntity<User> getProfile(Authentication authentication) {
        String uname = authentication.getName();
        return ResponseEntity.ok(userService.getProfile(uname));
    }
}
