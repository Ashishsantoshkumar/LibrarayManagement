package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Book;
import com.example.demo.Repository.BookRepository;

import jakarta.transaction.Transactional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    public void createBook(Book book) {
        bookRepository.save(book);
    }

    @Transactional
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Transactional
    public List<Book> getAllBooksById(Long id) {
        List<Book> bo = bookRepository.findAllById(id);

        if (bo.isEmpty()) {
            throw new RuntimeException("as all list in books is not fetching");
        }
        
        return bo;
    }

    @Transactional
    public Book getBookById(Long id) {
        return bookRepository.findById(id);
    }
}
