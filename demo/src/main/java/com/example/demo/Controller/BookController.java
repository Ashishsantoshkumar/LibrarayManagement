package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Book;
import com.example.demo.Service.BookService;

@RestController
@RequestMapping("/api/book")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/post")
    public ResponseEntity<String> createBook(@RequestBody Book book){
        bookService.createBook(book);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Book Creation sucessfully:");
    }

    @GetMapping()
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> list = bookService.getAllBooks();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/one/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);

        return ResponseEntity.ok(book);
    }


    @GetMapping("/all")
    public ResponseEntity<List<Book>> getAllBookById(@RequestParam Long id) {
        List<Book> book = bookService.getAllBooksById(id);

        return ResponseEntity.ok(book);
    }
    
}
