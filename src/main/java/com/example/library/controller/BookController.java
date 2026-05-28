package com.example.library.controller;

import com.example.library.model.entity.Book;
import com.example.library.model.dto.request.BookPatchRequest;
import com.example.library.model.dto.request.BookRequest;
import com.example.library.model.dto.response.ApiDataResponse;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Book>>> getAllBooks() {
        log.info("[REQUEST] GET /api/books");

        List<Book> data = bookService.getAllBooks();

        log.info("[RESPONSE] GET /api/books | 200 OK | count={}", data.size());
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Lấy danh sách sách thành công",
                        data,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Book>> getBookById(
            @PathVariable Long id) {

        log.info("[REQUEST] GET /api/books/{}", id);

        Book data = bookService.getBookById(id);

        log.info("[RESPONSE] GET /api/books/{} | 200 OK", id);
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Lấy thông tin sách thành công",
                        data,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Book>> createBook(
            @Valid @RequestBody BookRequest request) {

        log.info("[REQUEST] POST /api/books | body={}", request);

        Book data = bookService.createBook(request);

        log.info("[RESPONSE] POST /api/books | 201 Created | id={}", data.getId());
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thêm sách thành công",
                        data,
                        HttpStatus.CREATED
                ),
                HttpStatus.CREATED
        );
    }



    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Book>> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        log.info("[REQUEST] PUT /api/books/{} | body={}", id, request);

        Book data = bookService.updateBook(id, request);

        log.info("[RESPONSE] PUT /api/books/{} | 200 OK", id);
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Cập nhật sách thành công",
                        data,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }


    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Book>> patchBook(
            @PathVariable Long id,
            @Valid @RequestBody BookPatchRequest request) {

        log.info("[REQUEST] PATCH /api/books/{} | body={}", id, request);

        Book data = bookService.patchBook(id, request);

        log.info("[RESPONSE] PATCH /api/books/{} | 200 OK", id);
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Cập nhật một phần sách thành công",
                        data,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Void>> deleteBook(
            @PathVariable Long id) {

        log.info("[REQUEST] DELETE /api/books/{}", id);

        bookService.deleteBook(id);

        log.info("[RESPONSE] DELETE /api/books/{} | 204 No Content", id);
        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Xóa sách thành công",
                        null,
                        HttpStatus.NO_CONTENT
                ),
                HttpStatus.NO_CONTENT
        );
    }
}
