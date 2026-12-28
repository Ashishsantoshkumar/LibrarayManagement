package com.example.demo.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity

public class BorrowedRecord {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate borrowDate;
   
    private LocalDate returnDate;

    // @Enumerated(EnumType.STRING)
    // private BorrowStatus status;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
    
    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    public BorrowedRecord(Book book, LocalDate borrowDate, Long id, LocalDate returnDate, Student student) {
        this.book = book;
        this.borrowDate = borrowDate;
 
        this.id = id;
        this.returnDate = returnDate;
        this.student = student;
    }

    public BorrowedRecord() {
    }


    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    // public LocalDate getDueDate() {
    //     return dueDate;
    // }

    // public void setDueDate(LocalDate dueDate) {
    //     this.dueDate = dueDate;
    // }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
    
}
