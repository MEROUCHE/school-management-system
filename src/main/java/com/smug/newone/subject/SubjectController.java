package com.smug.newone.subject;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("subject")
public class SubjectController {
    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping("subjects")
    public List<Subject> getSubjects() {
        return subjectService.getAllSubjects();
    }

    @PostMapping("new")
    public void createSubject(@RequestBody Subject subject) {
        subjectService.addSubject(subject);
    }
}
