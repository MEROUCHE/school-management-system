package com.smug.newone.teaching;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("teaching")
public class TeachingController {

    private final TeachingService teachingService;

    public TeachingController(TeachingService teachingService) {
        this.teachingService = teachingService;
    }

    @GetMapping("teachers")
    public List<Teaching> getAllTeachingAssignments() {
        return teachingService.getAllTeachingAssignments();
    }

    @PostMapping("new")
    public void assignTeacherToClass(@RequestBody Teaching teaching) {
        teachingService.addAssignment(teaching);
    }

    @DeleteMapping("{teaching_id}")
    public void deleteAssignment(@PathVariable Long id) {
        teachingService.deleteAssignment(id);
    }
}