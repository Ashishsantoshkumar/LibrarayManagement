package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.BorrowedRecord;
import com.example.demo.Repository.BorrowRepository;

import jakarta.transaction.Transactional;

@Service
public class BorrowService {

    private final BorrowRepository borrowRepository;

    public BorrowService(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }

    @Transactional
    public void createBorrowRecord(BorrowedRecord record) {
        borrowRepository.save(record);
    }

    @Transactional
    public List<BorrowedRecord> getAllBorrowRecords() {
        return borrowRepository.findAll();
    }

    @Transactional
    public BorrowedRecord getBorrowRecordById(Long id) {
        return borrowRepository.findById(id);
    }
}
