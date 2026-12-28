package com.example.demo.Service;

import java.util.List;
// import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.LibraryCardResponseDto;
import com.example.demo.Entity.LibraryCard;
import com.example.demo.Repository.LibraryCardRepository;

import jakarta.transaction.Transactional;

@Service
public class LibraryCardService {

    private final LibraryCardRepository libraryCardRepository;

    public LibraryCardService(LibraryCardRepository libraryCardRepository) {
        this.libraryCardRepository = libraryCardRepository;
    }

    @Transactional

    public void createLibraryCard(LibraryCard libraryCard) {
        libraryCardRepository.save(libraryCard);
    }

    @Transactional
    public List<LibraryCard> getAllLibraryCards() {
        return libraryCardRepository.findAll();
    }

    @Transactional
    public LibraryCardResponseDto getLibraryCardById(Long id) {
        LibraryCard library = libraryCardRepository.findById(id);
        if (library == null) {
            throw new RuntimeException("Library card not found with id: " + id);
        }
        return mapToLibraryDto(library);
    }

    private LibraryCardResponseDto mapToLibraryDto(LibraryCard lib) {
        LibraryCardResponseDto res = new LibraryCardResponseDto();
        res.setId(lib.getId());
        res.setCardNumber(lib.getCardNumber());
        res.setIssueDate(lib.getIssueDate());
        res.setExpiryDate(lib.getExpiryDate());

        if (lib.getStudent() != null) {
            res.setStudentName(lib.getStudent().getName());
            res.setStudentId(lib.getStudent().getId());
        }
        return res;
    }
}
