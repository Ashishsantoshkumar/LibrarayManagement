package com.example.demo.Dto;

import java.util.List;

public class BookAuthorsResponseDto {

    private Long authorId;
    private String authorName;
    private List<String> bookNames;

    public BookAuthorsResponseDto() {
    }

    public BookAuthorsResponseDto(Long authorId, String authorName, List<String> bookNames) {
        this.authorId = authorId;
        this.authorName = authorName;
        this.bookNames = bookNames;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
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
