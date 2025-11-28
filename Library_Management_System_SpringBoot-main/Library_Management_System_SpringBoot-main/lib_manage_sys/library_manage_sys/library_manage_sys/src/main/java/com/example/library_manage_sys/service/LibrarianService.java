package com.example.library_manage_sys.service;

import com.example.library_manage_sys.model.Book;
import com.example.library_manage_sys.model.Borrow;
import com.example.library_manage_sys.model.User;
import com.example.library_manage_sys.repository.Bookrepository;
import com.example.library_manage_sys.repository.BorrowBooksRepository;
import com.example.library_manage_sys.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class LibrarianService {

    BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder(12);

    @Autowired
    Bookrepository bookrepository;

    @Autowired
    BorrowBooksRepository borrowBooksRepository;
    @Autowired
    UserRepository userRepository;

    public void addbook(Book book) {
        bookrepository.save(book);

    }
    public String updatebook(int id,Book book) {
        Optional<Book> existingBook = bookrepository.findById(id);
        if(existingBook.isPresent())
        {
            bookrepository.save(book);
            return "updated successfully";
        }
        return "Id not Found";
    }

    public String deletebook(int id) {
        Optional<Book> existingBook = bookrepository.findById(id);
        if(existingBook.isPresent())
        {
            bookrepository.deleteById(id);
            return "Deleted Successfully";
        }
        return "Id not found";

    }



    public Optional<Book> getbookbyid(int id) {
        Optional<Book> existingBook = bookrepository.findById(id);
        if(existingBook.isPresent())
        {
            return existingBook;
        }
        return existingBook;
    }





    public String deleteuser(int id) {
        Optional<User> existingUser = userRepository.findById(id);
        if(existingUser.isPresent())
        {
            userRepository.deleteById(id);
            return "Deleted Successfully";
        }
        return "Id not found";
    }

    public List<User> getalluser() {
        return userRepository.findAllBYRole();
    }

    public Optional<User> getuserbyid(int id) {
        return userRepository.findById(id);
    }




    public List<Borrow> allborrowbooks() {
        return borrowBooksRepository.findAllBorrowBooks();
    }


    public String updateUserById(int id, String name, String username, String password, String email, String contactno, Date dob) {
        Optional<User> existingUser=userRepository.findById(id);
        if(existingUser.isPresent()) {
            User user=existingUser.get();
            user.setName(name);
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            user.setEmail(email);
            user.setContactno(contactno);
            user.setDob(dob);
            userRepository.save(user);
            return "User Updated Successfully";
        }
        else
        {
            return "id not found";
        }


    }

    public Optional<User> findById(int id) {
        return userRepository.findById(id);
    }
}
