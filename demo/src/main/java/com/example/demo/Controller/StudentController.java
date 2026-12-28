package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Student;
import com.example.demo.Service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/post/{id}")
    public ResponseEntity<String> createStudent(@RequestBody Student student,@PathVariable Long id) {
        studentService.createStudent(student,id);
        
        return 
        ResponseEntity.
        status(HttpStatus.CREATED)
        .body("Student Creation sucessfully:");
    }

    @GetMapping("")
    public ResponseEntity<List<Student>> getAllStudents() {

       List<Student>list=studentService.getAllStudents();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {

        // return studentService.getStudentById(id)
        //         .map(ResponseEntity::ok)
        //         .orElse(ResponseEntity.notFound().build());


        Student st= studentService.getStudentById(id);

        return ResponseEntity.ok(st);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);

        return ResponseEntity.ok("Student deleted successfully:");
    }
}
