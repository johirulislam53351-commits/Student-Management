package com.example.studentapi.controller;
import com.example.studentapi.entity.Student;
import com.example.studentapi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/api/students")
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        Student saved_student = studentService.saveStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved_student);

    }
    @GetMapping("/api/students")
    public List<Student> getAllStudent() {
        List <Student> allStudentdetails = studentService.getAllStudent();
        return allStudentdetails;
    }
    @GetMapping("/api/students/{id}")
    public Student getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return student;
    }
    @DeleteMapping("/api/students/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
       studentService.deleteStudentById(id);
       return ResponseEntity.ok("Student Delete is Successfully");
    }
    @PutMapping("/api/students/{id}")
    public ResponseEntity<Student> updateStudentById(@PathVariable Long id, @RequestBody Student student) {
        Student updatedStudent = studentService.updateStudent(id,student);

        return ResponseEntity.ok(updatedStudent);
    }
}
