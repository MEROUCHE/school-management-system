package com.smug.newone.student;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("SchoolClass")
public class SchoolClassControler {
    private final SchoolClassService schoolClassService;

    public SchoolClassControler(SchoolClassService schoolClassService) {
        this.schoolClassService = schoolClassService;
    }

    @GetMapping("schoolClasses")
    public List<SchoolClass> getAllSchoolClasses(){
        return schoolClassService.getAllSchoolClasses();
    }
    @GetMapping(path = "{class_id}")
    public SchoolClass getScholClassById(@PathVariable Long class_id){
        return schoolClassService.getScholClassById(class_id);
    }

    @PostMapping("new")
    public void postSchoolClass(@RequestBody SchoolClass schoolClass){
        schoolClassService.postSchoolClass(schoolClass);
    }

    @DeleteMapping("delete")
    public void deleteAll(){
        schoolClassService.deleteAll();
    }
    @DeleteMapping("{class_id}")
    public void deleteById(@PathVariable Long class_id){
        schoolClassService.deleteById(class_id);
    }

    @PutMapping("{class_id}")
    public void updateSchoolClass(@PathVariable("class_id") Long class_id,
                              @RequestBody SchoolClass schoolClass) {
        schoolClassService.updateSchoolClass(class_id, schoolClass);
    }
}
