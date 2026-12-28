package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Entity.BookAuthor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class BookAuthorRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(BookAuthor author) {
        entityManager.persist(author);
    }

    public List<BookAuthor> findAll() {

        return entityManager
                .createQuery("SELECT a FROM BookAuthor a", BookAuthor.class)
                .getResultList();
                
    }

    public BookAuthor findById(Long id) {
        return entityManager.find(BookAuthor.class, id);
    }
}
