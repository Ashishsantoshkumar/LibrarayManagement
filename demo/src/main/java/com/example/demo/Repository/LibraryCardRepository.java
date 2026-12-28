package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.apache.tomcat.jni.Library;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Entity.LibraryCard;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class LibraryCardRepository {

    @PersistenceContext
    private EntityManager entityManager;

    
    public void save(LibraryCard libraryCard) {
       
         entityManager.persist(libraryCard);
    }

    public List<LibraryCard> findAll() {

        return entityManager.createQuery("SELECT c FROM LibraryCard c", LibraryCard.class)
                .getResultList();
    }

    public LibraryCard findById(Long id) {
        return entityManager.find(LibraryCard.class, id);
    }
}
