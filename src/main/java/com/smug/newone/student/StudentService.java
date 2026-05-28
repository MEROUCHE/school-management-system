package com.smug.newone.student;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void deleteAll() {
        studentRepository.deleteAll();
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public void postStudent(Student student) {
        studentRepository.save(student);
    }

    public Student getStudentById(Long studentId) {
        return studentRepository.findById(studentId).orElse(null);
    }

    public void deleteById(Long studentId) {
        studentRepository.deleteById(studentId);
    }

    @Transactional // Ensures the database update happens correctly
    public void updateStudent(Long studentId, Student studentDetails) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new IllegalStateException("Student with ID " + studentId + " does not exist"));

        if (studentDetails.getFname() != null) {
            student.setFname(studentDetails.getFname());
        }
        if (studentDetails.getLname() != null) {
            student.setLname(studentDetails.getLname());
        }
        if(studentDetails.getDb() != null){
            student.setDb(studentDetails.getDb());
        }
        if(studentDetails.getPb() != null){
            student.setPb(studentDetails.getPb());
        }
        studentRepository.save(student);
    }
}
