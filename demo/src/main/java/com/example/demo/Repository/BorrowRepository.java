package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Entity.BorrowedRecord;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class BorrowRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(BorrowedRecord record) {
        entityManager.persist(record);
    }

    public List<BorrowedRecord> findAll() {
        return entityManager
                .createQuery("SELECT r FROM BorrowedRecord r", BorrowedRecord.class)
                .getResultList();
    }

    public BorrowedRecord findById(Long id) {
        return entityManager.find(BorrowedRecord.class, id);
    }
}
