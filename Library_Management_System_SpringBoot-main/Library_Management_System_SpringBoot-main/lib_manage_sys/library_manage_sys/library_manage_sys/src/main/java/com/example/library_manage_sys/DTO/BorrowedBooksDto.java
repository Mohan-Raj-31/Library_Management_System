package com.example.library_manage_sys.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class BorrowedBooksDto {

    private String bookname;
    private String author;
    private String description;
    private LocalDate borrowdate;
    private int book_id;

}
