package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.BookAuthorsResponseDto;
import com.example.demo.Dto.BookResponseDto;
import com.example.demo.Entity.Book;
import com.example.demo.Entity.BookAuthor;
import com.example.demo.Repository.BookAuthorRepository;
import com.example.demo.Repository.BookRepository;

import jakarta.transaction.Transactional;

@Service
public class BookAuthorService {

    private final BookAuthorRepository bookAuthorRepository;
    private final BookRepository bookRepository;

    /** Injects the repositories required for managing authors and linking their books. */
    public BookAuthorService(BookAuthorRepository bookAuthorRepository, BookRepository bookRepository) {
        this.bookAuthorRepository = bookAuthorRepository;
        this.bookRepository = bookRepository;
    }

    /** Finds all books matching the given name, links them to the author, and saves the author; throws if no matching books exist. */
    @Transactional
    public void createAuthor(BookAuthor author, String name) {
        List<Book> book = bookRepository.findAllByName(name);

        if (book.isEmpty()) {
            throw new RuntimeException("this is list of author of savibg the book");
        }

        author.setBooks(book);

        bookAuthorRepository.save(author);
    }

    /** Fetches all authors from the database and maps them to BookAuthorsResponseDto objects; throws if no authors exist. */
    @Transactional
    public List<BookAuthorsResponseDto> getAllAuthors() {

        List<BookAuthor> list = bookAuthorRepository.findAll();

        if (list.isEmpty()) {
            throw new RuntimeException("this is :getAllAuthors: geting all list of author all list of response");
        }
        return maptoDtoListAuthor(list);
    }

    /** Finds a single author by ID and maps it to a BookResponseDto. */
    @Transactional
    public BookResponseDto getAuthorById(Long id) {
        BookAuthor auth = bookAuthorRepository.findById(id);
        return maptoDtoAuthor(auth);
    }

    /** Maps a BookAuthor entity to BookResponseDto (authorName + bookNames); throws if the author has no books. */
    private BookResponseDto maptoDtoAuthor(BookAuthor bookAuthor) {

        BookResponseDto res = new BookResponseDto();

        res.setAuthorName(bookAuthor.getName());

        List<String> bookNames = extractBookNames(bookAuthor);

        if (bookNames.isEmpty())
            throw new RuntimeException(" this meathod is maptoDtoAuthor as list in book name in bookauthor service is empty");

        res.setBookNames(bookNames);
        return res;

    }

    /** Maps a BookAuthor entity to BookAuthorsResponseDto (authorId + authorName + bookNames), allowing empty book lists. */
    private BookAuthorsResponseDto mapAuthorToDtoResponse(BookAuthor bookAuthor) {

        BookAuthorsResponseDto res = new BookAuthorsResponseDto();

        res.setAuthorId(bookAuthor.getId());
        res.setAuthorName(bookAuthor.getName());
        res.setBookNames(extractBookNames(bookAuthor));
        return res;

    }

    /** Extracts the list of book titles from a BookAuthor's linked Book entities. */
    private List<String> extractBookNames(BookAuthor bookAuthor) {
        List<String> bookNames = new ArrayList<>();
        for (Book book : bookAuthor.getBooks()) {
            bookNames.add(book.getName());
        }
        return bookNames;
    }

    /** Converts a list of BookAuthor entities into a list of BookAuthorsResponseDto objects. */
    private List<BookAuthorsResponseDto> maptoDtoListAuthor(List<BookAuthor> list) {

        List<BookAuthorsResponseDto> res = new ArrayList<>();
        for (BookAuthor n : list) {
            res.add(mapAuthorToDtoResponse(n));

        }
        return res;

    }
}
