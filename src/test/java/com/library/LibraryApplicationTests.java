package com.library;

import com.library.model.Book;
import com.library.repository.BookRepository;
import com.library.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LibraryApplicationTests {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookRepository bookRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void testSaveAndRetrieveBook() {
        Book book = new Book("Test Book", "Test Author", "978-1234567890", "Test Genre");
        Book saved = bookService.saveBook(book);

        assertNotNull(saved.getId());
        assertEquals("Test Book", saved.getTitle());
    }

    @Test
    void testGetAllBooks() {
        List<Book> books = bookService.getAllBooks();
        assertFalse(books.isEmpty());
    }

    @Test
    void testSearchBooks() {
        List<Book> results = bookService.searchBooks("Gatsby");
        assertFalse(results.isEmpty());
        assertTrue(results.get(0).getTitle().contains("Gatsby"));
    }

    @Test
    void testDeleteBook() {
        Book book = new Book("Delete Me", "Author", "978-0000000000", "Genre");
        Book saved = bookService.saveBook(book);
        Long id = saved.getId();

        bookService.deleteBook(id);
        assertFalse(bookRepository.findById(id).isPresent());
    }
}
