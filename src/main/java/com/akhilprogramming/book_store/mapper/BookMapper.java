package com.akhilprogramming.book_store.mapper;

import com.akhilprogramming.book_store.dto.Bookdto;
import com.akhilprogramming.book_store.entiti.Book;

public class BookMapper {

    public static Bookdto toDto(Book book){
        Bookdto bookdto= new Bookdto(book.bookId(),book.name(),book.price(),book.author(), book.description());
        return bookdto;
    }

    public static Book toEntity(Bookdto bookdto){
        Book book = new Book(bookdto.bookId(),bookdto.name(),bookdto.price(),bookdto.author(),bookdto.description());
        return book;
    }
}
