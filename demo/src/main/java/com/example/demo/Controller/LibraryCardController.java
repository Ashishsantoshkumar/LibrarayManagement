package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.LibraryCardResponseDto;
import com.example.demo.Entity.LibraryCard;
import com.example.demo.Service.LibraryCardService;

@RestController
@RequestMapping("/api/library")
public class LibraryCardController {

    private final LibraryCardService libraryCardService;

    public LibraryCardController(LibraryCardService libraryCardService) {
        this.libraryCardService = libraryCardService;
    }

    @PostMapping("/post")
    public ResponseEntity<String> createLibraryCard(@RequestBody LibraryCard libraryCard) {
        libraryCardService.createLibraryCard(libraryCard);
        return ResponseEntity.status(HttpStatus.CREATED).body("Libraray data is collected");
    }

    @GetMapping
    public ResponseEntity<List<LibraryCard>> getAllLibraryCards() {
        return ResponseEntity.ok(libraryCardService.getAllLibraryCards());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibraryCardResponseDto> getLibraryCardById(@PathVariable Long id) {
        LibraryCardResponseDto lib=libraryCardService.getLibraryCardById(id);
        return ResponseEntity.ok(lib);
    }
}
