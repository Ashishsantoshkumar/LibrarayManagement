package com.example.demo.Dto;

import java.time.LocalDate;

public class BorrowResponseDto {

    private String studentName;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private Long bookId;
    private String bookName;

    public BorrowResponseDto() {
    }

    public BorrowResponseDto(String studentName, LocalDate borrowDate, LocalDate returnDate, Long bookId,
            String bookName) {
        this.studentName = studentName;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.bookId = bookId;
        this.bookName = bookName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }
}
