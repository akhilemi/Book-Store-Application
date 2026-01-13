package com.akhilprogramming.book_store.controller;


import com.akhilprogramming.book_store.dto.Bookdto;
import com.akhilprogramming.book_store.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/book-store")
public class BookController {

    BookService bookService;

    public BookController(BookService bookService){
        this.bookService=bookService;
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcomeMessage(){
        return new ResponseEntity<>("Welcome to the book store",HttpStatus.OK);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<Bookdto> getBook(@PathVariable String bookId)
    {
        Bookdto bookdto = bookService.getBook(bookId);
        return new ResponseEntity<>(bookdto , HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<Bookdto>> getAllBooks()
    {
        List<Bookdto> bookdtoList = bookService.getAllBooks();
        return new ResponseEntity<>(bookdtoList ,HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<Bookdto> createBook(@RequestBody Bookdto bookdto)
    {
        Bookdto bookdto1 = bookService.createBook(bookdto);
        return new ResponseEntity<>(bookdto1,HttpStatus.OK);
    }

    @PutMapping("/")
    public ResponseEntity<Bookdto> updateBook(@RequestBody Bookdto bookdto)
    {
        Bookdto bookdto1 = bookService.updateBookName(bookdto);
        return new ResponseEntity<>(bookdto1,HttpStatus.OK);
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable String bookId)
    {
        bookService.deleteBookBybookId(bookId);
        return new ResponseEntity<String>("deleted successfully",HttpStatus.OK);
    }
}
