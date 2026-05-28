package com.smug.newone.grade;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GradeService {
    private final GradeRepository gradeRepository;

    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    public void addGrade(Grade grade) {
        gradeRepository.save(grade);
    }
}
