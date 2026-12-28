package com.example.demo.Dto;

import java.util.List;

public class BookResponseDto {

    private String authorName;
    private List<String> bookNames;

    public BookResponseDto() {
    }

    public BookResponseDto(String authorName, List<String> bookNames) {
        this.authorName = authorName;
        this.bookNames = bookNames;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public List<String> getBookNames() {
        return bookNames;
    }

    public void setBookNames(List<String> bookNames) {
        this.bookNames = bookNames;
    }
}
