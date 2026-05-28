package com.example.library.service;

import com.example.library.model.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.model.dto.request.BookRequest;
import com.example.library.repository.BookRepository;
import com.example.library.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Book book1;
    private Book book2;
    private BookRequest bookRequest;

    @BeforeEach
    void setUp() {
        book1 = new Book(1L, "Clean Code", "Robert C. Martin", "Programming", 5);
        book2 = new Book(2L, "The Pragmatic Programmer", "David Thomas", "Programming", 3);

        bookRequest = BookRequest.builder()
                .title("Clean Code")
                .author("Robert C. Martin")
                .category("Programming")
                .quantity(5)
                .build();
    }



    @Test
    @DisplayName("getAllBooks_returnList: Mock repository trả về 2 sách → Service trả về đúng 2 phần tử")
    void getAllBooks_returnList() {
        when(bookRepository.findAll()).thenReturn(List.of(book1, book2));

        List<Book> result = bookService.getAllBooks();

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getTitle()).isEqualTo("Clean Code");
        assertThat(result.get(1).getTitle()).isEqualTo("The Pragmatic Programmer");
        verify(bookRepository, times(1)).findAll();
    }



    @Test
    @DisplayName("getBookById_found: findById trả Optional có giá trị → Service trả về đúng Book")
    void getBookById_found() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));

        Book result = bookService.getBookById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo("Clean Code");
        verify(bookRepository, times(1)).findById(1L);
    }


    @Test
    @DisplayName("getBookById_notFound: findById trả Optional.empty() → ném BookNotFoundException")
    void getBookById_notFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.getBookById(99L))
                .isInstanceOf(BookNotFoundException.class)
                .hasMessageContaining("99");

        verify(bookRepository, times(1)).findById(99L);
    }


    @Test
    @DisplayName("createBook_success: Mock save → Service trả về Book vừa tạo, gọi save đúng 1 lần")
    void createBook_success() {
        when(bookRepository.save(any(Book.class))).thenReturn(book1);

        Book result = bookService.createBook(bookRequest);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo("Clean Code");
        verify(bookRepository, times(1)).save(any(Book.class));
    }



    @Test
    @DisplayName("deleteBook_notFound: findById trả Optional.empty() → ném BookNotFoundException, không gọi deleteById")
    void deleteBook_notFound() {
        when(bookRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> bookService.deleteBook(99L))
                .isInstanceOf(BookNotFoundException.class)
                .hasMessageContaining("99");

        verify(bookRepository, never()).deleteById(any());
    }
}
