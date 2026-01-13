package com.akhilprogramming.book_store.repo;

import com.akhilprogramming.book_store.entiti.Book;
import org.springframework.data.mongodb.repository.DeleteQuery;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

public interface BookRepository extends MongoRepository<Book,String> {

    @Query("{bookId : '?0'}")
    Book findBookbybookid(String bookId);

    @Query(value = "{ 'bookId' : { $eq : 0} }")
    @Update(pipeline = {"{'$set' : {'name' : ?1 }"})
    void updateMyBookNameBybookId(String bookId, String name);

    @DeleteQuery
    void deleteBookBybookId(String bookId);
}
