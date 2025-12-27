package com.examly.springapp.service;

import com.examly.springapp.model.Instructor;
import java.util.List;
import java.util.Optional;

public interface InstructorService {
    List<Instructor> findAll();
    Optional<Instructor> findById(Long id);
    Instructor save(Instructor instructor);
    org.springframework.data.domain.Page<Instructor> findAll(org.springframework.data.domain.Pageable pageable);
    List<Instructor> getInstructorsBySpecialization(String specialization);
}