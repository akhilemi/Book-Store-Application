package com.akhilprogramming.book_store.service.impl;

import com.akhilprogramming.book_store.dto.Bookdto;
import com.akhilprogramming.book_store.entiti.Book;
import com.akhilprogramming.book_store.mapper.BookMapper;
import com.akhilprogramming.book_store.repo.BookRepository;
import com.akhilprogramming.book_store.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BokServiceImpl implements BookService {


    BookRepository bookRepository;

    public  BokServiceImpl (BookRepository bookRepository)
    {
        this.bookRepository = bookRepository;
    }

    @Override
    public Bookdto getBook(String bookId) {

        Book book = bookRepository.findBookbybookid(bookId);
        Bookdto bookdto = BookMapper.toDto(book);
        return bookdto;
    }

    @Override
    public List<Bookdto> getAllBooks()
    {
        List<Book> books = bookRepository.findAll();
        List<Bookdto> bookdtoList = new ArrayList<>();
        for(Book book : books)
        {
            bookdtoList.add(BookMapper.toDto(book));
        }
        return bookdtoList;
    }

    @Override
    public Bookdto createBook(Bookdto bookdto)
    {
        Book book = bookRepository.insert(BookMapper.toEntity(bookdto));
        return BookMapper.toDto(book);
    }

    @Override
    public Bookdto updateBookName(Bookdto bookdto)
    {
        bookRepository.updateMyBookNameBybookId(bookdto.bookId() ,bookdto.name());
        Book book = bookRepository.findBookbybookid(bookdto.bookId());
        return BookMapper.toDto(book);
    }

    @Override
    public void deleteBookBybookId(String bookId)
    {
        bookRepository.deleteBookBybookId(bookId);
    }
}
