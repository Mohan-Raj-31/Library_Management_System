package com.example.library_manage_sys.repository;

import com.example.library_manage_sys.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Bookrepository extends JpaRepository<Book,Integer> {

    @Query(nativeQuery = true,value = "select * from book b where b.name like %:name%")
    List<Book> findByBookName(@Param("name") String name);

    @Query(nativeQuery = true,value = "select count(id) from book")
    int getBookCount();
}
