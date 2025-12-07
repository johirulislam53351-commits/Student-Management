package com.example.studentapi.service;
import com.example.studentapi.entity.Student;
import java.util.List;

public interface StudentService {
    public Student saveStudent(Student student);
    public List<Student> getAllStudent();
    public Student getStudentById(Long id);
    public void deleteStudentById(Long id);
    public Student updateStudent(Long id,Student student);



}
