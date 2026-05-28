package com.smug.newone.teaching;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TeachingService {

    private final TeachingRepository teachingRepository;

    public TeachingService(TeachingRepository teachingRepository) {
        this.teachingRepository = teachingRepository;
    }

    public List<Teaching> getAllTeachingAssignments() {
        return teachingRepository.findAll();
    }

    @Transactional
    public void addAssignment(Teaching teaching) {
        // Here, Hibernate handles the lookups of Teacher, SchoolClass,
        // and Subject objects from the database automatically.
        teachingRepository.save(teaching);
    }

    public void deleteAssignment(Long id) {
        boolean exists = teachingRepository.existsById(id);
        if (!exists) {
            throw new IllegalStateException("Assignment with id " + id + " does not exist");
        }
        teachingRepository.deleteById(id);
    }
}