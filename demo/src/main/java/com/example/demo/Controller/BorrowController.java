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

import com.example.demo.Dto.BorrowResponseDto;
import com.example.demo.Entity.BorrowedRecord;
import com.example.demo.Service.BorrowService;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping("/post")
    public ResponseEntity<String> createBorrowRecord(@RequestBody BorrowedRecord record,@RequestParam Long studId,@RequestParam Long bookId){
        borrowService.createBorrowRecord(record,studId ,bookId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("BorrowedRecord Creation sucessfully:");
    }

    @GetMapping("/")
    public ResponseEntity<List<BorrowResponseDto>> getAllBorrowRecords() {
        List<BorrowResponseDto> list = borrowService.getAllBorrowRecords();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowedRecord> getBorrowRecordById(@PathVariable Long id) {
        BorrowedRecord record = borrowService.getBorrowRecordById(id);

        return ResponseEntity.ok(record);
    }
}
