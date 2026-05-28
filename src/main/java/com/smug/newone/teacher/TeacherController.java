package com.smug.newone.teacher;

import com.smug.newone.student.Student;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("teacher")
public class TeacherController {
    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping("teachers")
    public List<Teacher> getAllteachers(){
        return teacherService.getAllTeachers();
    }
    @GetMapping(path = "{teacher_id}")
    public Teacher getTeacherById(@PathVariable Long teacher_id){
        return teacherService.getTeacherById(teacher_id);
    }

    @PostMapping("new")
    public void postTeacher(@RequestBody Teacher teacher){
        teacherService.postTeacher(teacher);
    }

    @DeleteMapping("delete")
    public void deleteAll(){
        teacherService.deleteAll();
    }
    @DeleteMapping("{teacher_id}")
    public void deleteById(@PathVariable Long teacher_id){
        teacherService.deleteById(teacher_id);
    }

    @PutMapping("{teacher_id}")
    public void updateTeacher(@PathVariable("teacher_id") Long teacher_id,
                              @RequestBody Teacher teacherDetails) {
        teacherService.updateTeacher(teacher_id, teacherDetails);
    }
}
