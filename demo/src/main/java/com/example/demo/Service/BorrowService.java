package com.example.demo.Service;

import com.example.demo.Service.LibraryCardService;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.BorrowResponseDto;
import com.example.demo.Entity.Book;
import com.example.demo.Entity.BorrowedRecord;
import com.example.demo.Entity.Student;
import com.example.demo.Repository.BookRepository;
import com.example.demo.Repository.BorrowRepository;
import com.example.demo.Repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
public class BorrowService {

    // private final LibraryCardService libraryCardService;
    private final BorrowRepository borrowRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;

    public BorrowService(BookRepository bookRepository, BorrowRepository borrowRepository,
            StudentRepository studentRepository) {
        this.bookRepository = bookRepository;
        this.borrowRepository = borrowRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createBorrowRecord(BorrowedRecord record, Long studId, Long bookId) {
        Student st = studentRepository.findById(studId);
        if (st == null) {
            throw new RuntimeException("Student not found with id: " + studId);
        }
        Book book = bookRepository.findById(bookId);
        if (book == null) {
            throw new RuntimeException("Student not found with id: " + bookId);
        }

        record.setBook(book);
        record.setStudent(st);
        borrowRepository.save(record);
    }

    @Transactional
    public List<BorrowResponseDto> getAllBorrowRecords() {

        List<BorrowedRecord> list = borrowRepository.findAll();

        return mapToResponseBorrowDtos(list);
    }

    @Transactional
    public BorrowedRecord getBorrowRecordById(Long id) {
        return borrowRepository.findById(id);
    }

    private List<BorrowResponseDto> mapToResponseBorrowDtos(List<BorrowedRecord> list) {

        List<BorrowResponseDto> ans = new ArrayList<>();

        for (BorrowedRecord rec : list) {
            if (rec == null) {
                continue;
            }

            BorrowResponseDto borrow = new BorrowResponseDto();
            borrow.setBorrowDate(rec.getBorrowDate());
            borrow.setReturnDate(rec.getReturnDate());

            if (rec.getBook() != null) {
                borrow.setBookId(rec.getBook().getId());
                borrow.setBookName(rec.getBook().getName());
            } else {
                throw new RuntimeException("Book not found for borrow record id: " + rec.getId());
            }

            if (rec.getStudent() != null) {
                borrow.setStudentName(rec.getStudent().getName());
            } else {
                throw new RuntimeException("Student not found for borrow record id: " + rec.getId());
            }

            ans.add(borrow);
        }

        if (ans.isEmpty()) {
            throw new RuntimeException("List is empty as if there is data then there is error :: checkk first ");

        }

        return ans;
    }

}
