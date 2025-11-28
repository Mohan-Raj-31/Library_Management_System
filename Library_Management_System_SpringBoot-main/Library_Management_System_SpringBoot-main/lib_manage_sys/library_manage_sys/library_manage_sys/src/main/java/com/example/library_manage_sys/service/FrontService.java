package com.example.library_manage_sys.service;

import com.example.library_manage_sys.model.Book;
import com.example.library_manage_sys.model.User;
import com.example.library_manage_sys.repository.Bookrepository;
import com.example.library_manage_sys.repository.BorrowBooksRepository;
import com.example.library_manage_sys.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Date;
import java.util.List;

@Service
public class FrontService {
    @Autowired
    Bookrepository bookrepository;

    @Autowired
    BorrowBooksRepository borrowBooksRepository;
    @Autowired
    UserRepository userRepository;

    BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder(12);

    public List<Book> getallbook() {

        return bookrepository.findAll();
    }

    public List<Book> searchbookbyname(String name) {

        return bookrepository.findByBookName(name);
    }

    public int usercount() {
        return userRepository.getUserCount();
    }

    public int bookcount() {
        return bookrepository.getBookCount();
    }

    public int borrowcount() {
        return borrowBooksRepository.getBorrowCount();
    }

    public String register(String name, String username, String password, String email, String contactno, Date dob) {

        User user = new User();
        user.setName(name);
        user.setUsername(username);
        user.setRole("USER");
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setContactno(contactno);
        user.setDob(dob);
        userRepository.save(user);
        return "User registered successfully!";
    }



}
