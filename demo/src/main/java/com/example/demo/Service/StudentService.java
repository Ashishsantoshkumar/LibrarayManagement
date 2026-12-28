package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.LibraryCard;
import com.example.demo.Entity.Student;
import com.example.demo.Repository.LibraryCardRepository;
import com.example.demo.Repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final LibraryCardRepository libraryCardRepository;

    public StudentService(StudentRepository studentRepository,LibraryCardRepository libraryCardRepository) {
        this.studentRepository = studentRepository;
        this.libraryCardRepository=libraryCardRepository;
    }

    @Transactional
    public void createStudent(Student student,Long id) {
        LibraryCard lib=libraryCardRepository.findById(id);
        student.setLibraryCard(lib);   
         studentRepository.save(student);
    }

    @Transactional
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Transactional
    public Student getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    @Transactional
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
