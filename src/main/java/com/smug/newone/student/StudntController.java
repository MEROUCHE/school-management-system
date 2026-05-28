package com.smug.newone.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("student")
public class StudntController {
    private final StudentService studentService;


    public StudntController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("students")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }
    @GetMapping(path = "{student_id}")
    public Student getStudent(@PathVariable Long student_id){
        return studentService.getStudentById(student_id);
    }

    @PostMapping("new")
    public void postStudent(@RequestBody Student student){
        studentService.postStudent(student);
    }

    @DeleteMapping("delete")
    public void deleteAllStudents(){
        studentService.deleteAll();
    }
    @DeleteMapping("{student_id}")
    public void deleteAllStudents(@PathVariable Long student_id){
        studentService.deleteById(student_id);
    }

    @PutMapping("{studentId}")
    public void updateStudent(@PathVariable("studentId") Long student_Id,
                              @RequestBody Student studentDetails) {
        studentService.updateStudent(student_Id, studentDetails);
    }


}
