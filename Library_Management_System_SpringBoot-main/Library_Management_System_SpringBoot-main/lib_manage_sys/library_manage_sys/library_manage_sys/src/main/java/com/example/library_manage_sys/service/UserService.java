package com.example.library_manage_sys.service;

import com.example.library_manage_sys.DTO.BorrowedBooksDto;
import com.example.library_manage_sys.model.Book;
import com.example.library_manage_sys.model.Borrow;
import com.example.library_manage_sys.model.User;
import com.example.library_manage_sys.repository.Bookrepository;
import com.example.library_manage_sys.repository.BorrowBooksRepository;
import com.example.library_manage_sys.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    BorrowBooksRepository borrowBooksRepository;
    @Autowired
    Bookrepository bookrepository;
    @Autowired
    UserRepository userRepository;

    BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder(12);

    public String borrowbook(int bookId, String username) {
        User authUser = userRepository.getByUsername(username);
        int userId = authUser.getReg_id();
        Optional<Book> optbook=bookrepository.findById(bookId);
        Optional<User> optuser=userRepository.findById(userId);
        if(optbook.isPresent()&&optuser.isPresent())
        {
            Book book=optbook.get();
            User user=optuser.get();
            if(book.getAvailable_books()>0)
            {
                book.setAvailable_books(book.getAvailable_books()-1);
                Borrow borrow=new Borrow();
                borrow.setBook_id(bookId);
                borrow.setBook(book.getName());
                borrow.setUser_id(userId);
                borrow.setUsername(user.getUsername());
                borrow.setBorrow_date(LocalDate.now());
                borrowBooksRepository.save(borrow);
                bookrepository.save(book);
                return "Borrow the book successfully";
            }
            else {
                return "Book is currently unavailable";
            }
        }
        else {
            return "Invalid Bookid Please Try Again... ";
        }
    }

    public String returnbook(int bookId,Date borrow_date, String username) {
        {
            User user = userRepository.getByUsername(username);
            int userId =user.getReg_id();
            Optional<Borrow> optBorrow=borrowBooksRepository.findByBook_idAndUser_idAndReturn_dateIsNull(bookId,userId,borrow_date);
            Optional<Book> optbook=bookrepository.findById(bookId);
            if(optBorrow.isPresent()&&optbook.isPresent())
            {
                Borrow borrow=optBorrow.get();
                Book book=optbook.get();

                borrow.setReturn_date(LocalDate.now());
                book.setAvailable_books(book.getAvailable_books()+1);

                borrowBooksRepository.save(borrow);
                bookrepository.save(book);
                return "Book returned Successfully";
            }
            else {
                return "No such borrow record found";
            }
        }
    }

    public List<BorrowedBooksDto> getBorrowedBooks(String username) {
        User user = userRepository.getByUsername(username);
        int user_id=user.getReg_id();
        List<Object[]> rows = borrowBooksRepository.findBorrowedBooksRaw(user_id);

        return rows.stream()
                .map(r -> new BorrowedBooksDto(
                        (String) r[0],           // book name
                        (String) r[1],           // author
                        (String) r[2],           // description
                        ((java.sql.Date) r[3]).toLocalDate() , // borrow_date
                        (Integer) r[4]  //book id
                ))
                .toList();
    }

    public int getBorrowCount(String username) {
        User user = userRepository.getByUsername(username);
        int regId=user.getReg_id();
        return borrowBooksRepository.getBorrowCountForOneUser(regId);
    }


    public void updateuser(String uname,String name,String username,String password,String email,String contactno,Date dob) {

        User user = userRepository.getByUsername(uname);
        user.setName(name);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail( email);
        user.setContactno(contactno);
        user.setDob(dob);
        userRepository.save(user);
    }

    public User getProfile(String uname) {

        return userRepository.getByUsername(uname);
    }


}
