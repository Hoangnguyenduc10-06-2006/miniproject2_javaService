package com.example.library.service.impl;

import com.example.library.model.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.model.dto.request.BookPatchRequest;
import com.example.library.model.dto.request.BookRequest;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;


    @Override
    public List<Book> getAllBooks() {
        log.debug("[GET_ALL] Nhận request lấy toàn bộ sách");

        List<Book> books = bookRepository.findAll();

        log.info("[GET_ALL] Thành công | Tổng số sách: {}", books.size());
        return books;
    }


    @Override
    public Book getBookById(Long id) {
        log.debug("[GET_BY_ID] Nhận request | id={}", id);

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("[GET_BY_ID] Không tìm thấy sách | id={}", id);
                    return new BookNotFoundException(id);
                });

        log.info("[GET_BY_ID] Thành công | id={}, title='{}'", book.getId(), book.getTitle());
        return book;
    }


    @Override

    public Book createBook(BookRequest request) {
        log.debug("[CREATE] Nhận request | title='{}', author='{}', category='{}', quantity={}",
                request.getTitle(), request.getAuthor(),
                request.getCategory(), request.getQuantity());

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setCategory(request.getCategory());
        book.setQuantity(request.getQuantity());

        Book saved = bookRepository.save(book);

        log.info("[CREATE] Thành công | id={}, title='{}'", saved.getId(), saved.getTitle());
        return saved;
    }


    @Override

    public Book updateBook(Long id, BookRequest request) {
        log.debug("[UPDATE] Nhận request | id={}, title='{}', author='{}', quantity={}",
                id, request.getTitle(), request.getAuthor(), request.getQuantity());

        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("[UPDATE] Không tìm thấy sách để cập nhật | id={}", id);
                    return new BookNotFoundException(id);
                });

        existing.setTitle(request.getTitle());
        existing.setAuthor(request.getAuthor());
        existing.setCategory(request.getCategory());
        existing.setQuantity(request.getQuantity());

        Book updated = bookRepository.save(existing);

        log.info("[UPDATE] Thành công | id={}, title='{}'", updated.getId(), updated.getTitle());
        return updated;
    }

    @Override
    public Book patchBook(Long id, BookPatchRequest request) {
        log.debug("[PATCH] Nhận request | id={}, patchData={}", id, request);

        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("[PATCH] Không tìm thấy sách để patch | id={}", id);
                    return new BookNotFoundException(id);
                });
        if (request.getTitle()    != null) existing.setTitle(request.getTitle());
        if (request.getAuthor()   != null) existing.setAuthor(request.getAuthor());
        if (request.getCategory() != null) existing.setCategory(request.getCategory());
        if (request.getQuantity() != null) existing.setQuantity(request.getQuantity());

        Book patched = bookRepository.save(existing);

        log.info("[PATCH] Thành công | id={}, title='{}'", patched.getId(), patched.getTitle());
        return patched;
    }

    @Override
    public void deleteBook(Long id) {
        log.debug("[DELETE] Nhận request | id={}", id);

        if (!bookRepository.existsById(id)) {
            log.error("[DELETE] Không tìm thấy sách để xóa | id={}", id);
            throw new BookNotFoundException(id);
        }

        bookRepository.deleteById(id);

        log.info("[DELETE] Thành công | id={}", id);
    }
}
