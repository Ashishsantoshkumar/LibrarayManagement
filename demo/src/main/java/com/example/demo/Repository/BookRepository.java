package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Entity.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class BookRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(Book book) {
        entityManager.persist(book);
    }

    public List<Book> findAll() {
        return entityManager
                .createQuery("SELECT b FROM Book b", Book.class)
                .getResultList();
    }

    public List<Book> findAllById(Long ids) {
        return entityManager
                .createQuery("SELECT b FROM Book b WHERE b.id = :id", Book.class)
                .setParameter("id", ids)
                .getResultList();
    }

    public List<Book> findAllByName(String name){
        return entityManager
                .createQuery("SELECT b FROM Book b WHERE b.name = :name", Book.class)
                .setParameter("name", name)
                .getResultList();
    }

    public Book findById(Long id) {
        return entityManager.find(Book.class, id);
    }
}
