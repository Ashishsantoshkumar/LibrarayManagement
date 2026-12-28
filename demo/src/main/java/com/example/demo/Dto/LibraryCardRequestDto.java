package com.example.demo.Dto;

import java.time.LocalDate;

public class LibraryCardRequestDto {

    private String cardNumber;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private Long studentId;

    public LibraryCardRequestDto() {
    }

    public LibraryCardRequestDto(String cardNumber, LocalDate issueDate, LocalDate expiryDate, Long studentId) {
        this.cardNumber = cardNumber;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
        this.studentId = studentId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
}
