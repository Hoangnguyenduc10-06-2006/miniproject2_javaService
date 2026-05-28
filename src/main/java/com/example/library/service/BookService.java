package com.example.library.service;

import com.example.library.model.dto.request.BookPatchRequest;
import com.example.library.model.dto.request.BookRequest;
import com.example.library.model.entity.Book;

import java.util.List;

public interface BookService {


    List<Book> getAllBooks();


    Book getBookById(Long id);


    Book createBook(BookRequest request);


    Book updateBook(Long id, BookRequest request);


    Book patchBook(Long id, BookPatchRequest request);


    void deleteBook(Long id);
}
