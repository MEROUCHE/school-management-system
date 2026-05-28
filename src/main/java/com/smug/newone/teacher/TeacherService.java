package com.smug.newone.teacher;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public void deleteAll() {
        teacherRepository.deleteAll();
    }

    public List<Teacher> getAllTeachers(){
        return teacherRepository.findAll();
    }

    public void postTeacher(Teacher teacher) {
        teacherRepository.save(teacher);
    }

    public Teacher getTeacherById(Long teacher_id) {
        return teacherRepository.findById(teacher_id).orElse(null);
    }

    public void deleteById(Long teacher_id) {
        teacherRepository.deleteById(teacher_id);
    }

    @Transactional // Ensures the database update happens correctly
    public void updateTeacher(Long teacher_id, Teacher teacherDetails) {
        Teacher teacher = teacherRepository.findById(teacher_id).orElseThrow(() -> new IllegalStateException("Student with ID " + teacher_id + " does not exist"));

        if (teacherDetails.getFname() != null) {
            teacher.setFname(teacherDetails.getFname());
        }
        if (teacherDetails.getLname() != null) {
            teacher.setLname(teacherDetails.getLname());
        }
        if(teacherDetails.getDb() != null){
            teacher.setDb(teacherDetails.getDb());
        }
        if(teacherDetails.getPb() != null){
            teacher.setPb(teacherDetails.getPb());
        }
        teacherRepository.save(teacher);
    }
}
