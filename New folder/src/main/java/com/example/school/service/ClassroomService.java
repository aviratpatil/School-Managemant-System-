package com.example.school.service;

import com.example.school.model.Classroom;
import com.example.school.repository.ClassroomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ClassroomService {
    private final ClassroomRepository classroomRepository;

    public ClassroomService(ClassroomRepository classroomRepository) {
        this.classroomRepository = classroomRepository;
    }

    public List<Classroom> getAll() { return classroomRepository.findAll(); }
    public Classroom getById(Long id) { return classroomRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Classroom not found: " + id)); }
    public Classroom create(Classroom c) { return classroomRepository.save(c); }
    public Classroom update(Long id, Classroom updated) {
        Classroom existing = getById(id);
        existing.setName(updated.getName());
        existing.setSection(updated.getSection());
        existing.setStrength(updated.getStrength());
        return classroomRepository.save(existing);
    }
    public void delete(Long id) { classroomRepository.deleteById(id); }
}


