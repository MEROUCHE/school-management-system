package com.smug.newone.student;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SchoolClassService {
    private final SchoolClassRepository schoolClassRepository;

    public SchoolClassService(SchoolClassRepository schoolClassRepository) {
        this.schoolClassRepository = schoolClassRepository;
    }

    public void deleteAll() {
        schoolClassRepository.deleteAll();
    }

    public List<SchoolClass> getAllSchoolClasses(){
        return schoolClassRepository.findAll();
    }

    public void postSchoolClass(SchoolClass schoolClass) {
        schoolClassRepository.save(schoolClass);
    }

    public SchoolClass getScholClassById(Long class_id) {
        return schoolClassRepository.findById(class_id).orElse(null);
    }

    public void deleteById(Long class_id) {
        schoolClassRepository.deleteById(class_id);
    }

    @Transactional // Ensures the database update happens correctly
    public void updateSchoolClass(Long class_id, SchoolClass shcoolClassDetails) {
        SchoolClass schoolClass = schoolClassRepository.findById(class_id).orElseThrow(() -> new IllegalStateException("Student with ID " + class_id + " does not exist"));

        if (shcoolClassDetails.getClassName() != null) {
            schoolClass.setClassName(shcoolClassDetails.getClassName());
        }
        if (shcoolClassDetails.getClassRoomNbr() != null) {
            schoolClass.setClassRoomNbr(shcoolClassDetails.getClassRoomNbr());

        }
        if(shcoolClassDetails.getStudents() != null){
            schoolClass.setStudents(shcoolClassDetails.getStudents());
        }
        schoolClassRepository.save(schoolClass);
    }
}
