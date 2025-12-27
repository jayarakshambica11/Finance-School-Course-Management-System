package com.examly.springapp.service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepo repository;

    public InstructorServiceImpl(InstructorRepo repository) {
        this.repository = repository;
    }

    public List<Instructor> findAll() {
        return repository.findAll();
    }

    public Optional<Instructor> findById(Long id) {
        return repository.findById(id);
    }

    public Instructor save(Instructor instructor) {
        return repository.save(instructor);
    }

    public org.springframework.data.domain.Page<Instructor> findAll(org.springframework.data.domain.Pageable pageable) {
        return repository.findAll(pageable);
    }
    
    @Override
    public List<Instructor> getInstructorsBySpecialization(String specialization) {
        return repository.findBySpecialization(specialization);
    }
}