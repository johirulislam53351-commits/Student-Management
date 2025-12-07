package com.example.studentapi.service;
import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;
    @Override
    public Student saveStudent(Student student) {
       Student student_saved=studentRepository.save(student);
       return student_saved;

    }

    @Override
    public List<Student> getAllStudent() {
       return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        Optional<Student> optional=studentRepository.findById(id);
        Student student = null;
        if(optional.isPresent()) {
            student=optional.get();

        } else {
            throw new RuntimeException("student not found" + id);
        }
        return student;
    }

    @Override
    public void deleteStudentById(Long id) {
        Optional<Student> student =studentRepository.findById(id);
        if(student.isPresent()){
            Student student_found=student.get();

        }else {
            throw new RuntimeException("student not found" + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public Student updateStudent(Long id,Student student) {
       Student existingStudent = studentRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("student not found"));
        existingStudent.setStudentName(student.getStudentName());
        existingStudent.setStudentEmail(student.getStudentEmail());
        existingStudent.setStudentBranch(student.getStudentBranch());
        existingStudent.setStudentPercentage(student.getStudentPercentage());
        return studentRepository.save(existingStudent);

    }


}
