package com.example.library_manage_sys.repository;

import com.example.library_manage_sys.model.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowBooksRepository extends JpaRepository<Borrow,Integer> {

    @Query(nativeQuery = true,value ="SELECT * FROM Borrow b WHERE b.book_id = :book_id AND b.user_id = :user_id AND b.borrow_date = :borrow_date AND b.return_date IS NULL Limit 1")
    Optional<Borrow> findByBook_idAndUser_idAndReturn_dateIsNull(@Param("book_id")int book_id, @Param("user_id") int user_id, @Param("borrow_date") Date borrow_date);

    @Query(nativeQuery = true,value = "SELECT COUNT(b_id) FROM borrow WHERE return_date IS NULL")
    int getBorrowCount();

    @Query(value = """
    SELECT bo.name, bo.author, bo.description, b.borrow_date ,b.book_id
    FROM borrow b
    JOIN book bo ON b.book_id = bo.id
    WHERE b.user_id = :user_id AND b.return_date IS NULL
    """,
            nativeQuery = true)
    List<Object[]> findBorrowedBooksRaw(@Param("user_id") int user_id);

    @Query(nativeQuery = true,value = "SELECT COUNT(b_id) FROM borrow b where b.user_id = :user_id AND return_date IS NULL")
    int getBorrowCountForOneUser(@Param("user_id") int user_id);

    @Query(nativeQuery = true,value = "select * from borrow")
    List<Borrow> findAllBorrowBooks();
}
