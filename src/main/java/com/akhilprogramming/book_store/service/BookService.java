package com.akhilprogramming.book_store.service;

import com.akhilprogramming.book_store.dto.Bookdto;
import com.akhilprogramming.book_store.entiti.Book;

import java.util.List;

public interface BookService {
    public Bookdto getBook(String bookId);

    public List<Bookdto> getAllBooks();

    public Bookdto createBook(Bookdto bookdto);

    public Bookdto updateBookName(Bookdto bookdto);

    public  void deleteBookBybookId(String bookId);
}
