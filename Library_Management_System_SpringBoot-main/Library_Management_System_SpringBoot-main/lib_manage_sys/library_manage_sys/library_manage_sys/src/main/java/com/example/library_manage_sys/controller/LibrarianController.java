package com.example.library_manage_sys.controller;

import com.example.library_manage_sys.model.Book;
import com.example.library_manage_sys.model.Borrow;
import com.example.library_manage_sys.model.User;
import com.example.library_manage_sys.repository.UserRepository;
import com.example.library_manage_sys.service.LibrarianService;
import com.example.library_manage_sys.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500","http://localhost:63342"})
public class LibrarianController {

    @Autowired
    LibrarianService librarianService;

    @PostMapping("/librarian/add-book")
    public ResponseEntity<String> addbook(@RequestParam int id,
                                          @RequestParam String name,
                                          @RequestParam String author,
                                          @RequestParam String description,
                                          @RequestParam int available_books) {
        Book book = new Book(id, name, author, description, available_books);
        librarianService.addbook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body("Book Added Successfully");
    }

    @PutMapping("/librarian/update-book")
    public ResponseEntity<String> updatebook(@RequestParam int id,
                                             @RequestParam String name,
                                             @RequestParam String author,
                                             @RequestParam String description,
                                             @RequestParam int available_books) {
        Book book = new Book(id, name, author, description, available_books);
        return ResponseEntity.ok(librarianService.updatebook(id, book));
    }

    @DeleteMapping("/librarian/delete-book/{id}")
    public ResponseEntity<String> deletebook(@PathVariable int id) {
        return ResponseEntity.ok(librarianService.deletebook(id));
    }

    @GetMapping("/librarian/search-book/{id}")
    public ResponseEntity<Optional<Book>> getbookbyid(@PathVariable int id) {
        return ResponseEntity.ok(librarianService.getbookbyid(id));
    }

    @DeleteMapping("/librarian/delete-user/{id}")
    public ResponseEntity<String> deleteuser(@PathVariable int id) {
        return ResponseEntity.ok(librarianService.deleteuser(id));
    }

    @GetMapping("/librarian/all-user")
    public ResponseEntity<List<User>> getalluser() {
        return ResponseEntity.ok(librarianService.getalluser());
    }

    @GetMapping("/librarian/getuserbyid")
    public ResponseEntity<Optional<User>> getuserbyid(@RequestParam int id) {
        return ResponseEntity.ok(librarianService.getuserbyid(id));
    }

    @GetMapping("/librarian/all-borrow-books")
    public ResponseEntity<List<Borrow>> allborrowbooks() {
        return ResponseEntity.ok(librarianService.allborrowbooks());
    }

    @GetMapping("/librarian/profile/{id}")
    public ResponseEntity<Optional<User>> findById(@PathVariable int id) {
        return ResponseEntity.ok(librarianService.findById(id));
    }

    @PutMapping("/librarian/update-user/{id}")
    public ResponseEntity<String> updateUserById(@PathVariable int id,
                                                 @RequestParam String name,
                                                 @RequestParam String username,
                                                 @RequestParam String password,
                                                 @RequestParam String email,
                                                 @RequestParam String contactno,
                                                 @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date dob) {

        return ResponseEntity.ok(librarianService.updateUserById(id, name, username, password, email, contactno, dob));
    }

}
