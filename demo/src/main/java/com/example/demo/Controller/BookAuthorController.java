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

import com.example.demo.Dto.BookAuthorsResponseDto;
import com.example.demo.Dto.BookResponseDto;
import com.example.demo.Entity.BookAuthor;
import com.example.demo.Service.BookAuthorService;

@RestController
@RequestMapping("/api/author")
public class BookAuthorController {

    private final BookAuthorService bookAuthorService;

    public BookAuthorController(BookAuthorService bookAuthorService) {
        this.bookAuthorService = bookAuthorService;
    }

    @PostMapping("/post")
    public ResponseEntity<String> createAuthor(@RequestBody BookAuthor author,@RequestParam String name){
        bookAuthorService.createAuthor(author,name);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("BookAuthor Creation sucessfully with book name :" + name);
    }

    @GetMapping()
    public ResponseEntity<List<BookAuthorsResponseDto>> getAllAuthors() {
        List<BookAuthorsResponseDto> list = bookAuthorService.getAllAuthors();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getAuthorById(@PathVariable Long id) {
        BookResponseDto resDto = bookAuthorService.getAuthorById(id);

        return ResponseEntity.ok(resDto);
    }
}
