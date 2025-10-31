package com.example.school.service;

import com.example.school.model.Subject;
import com.example.school.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class SubjectService {
    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    public List<Subject> getAll() { return subjectRepository.findAll(); }
    public Subject getById(Long id) { return subjectRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Subject not found: " + id)); }
    public Subject create(Subject s) { return subjectRepository.save(s); }
    public Subject update(Long id, Subject updated) {
        Subject existing = getById(id);
        existing.setCode(updated.getCode());
        existing.setName(updated.getName());
        return subjectRepository.save(existing);
    }
    public void delete(Long id) { subjectRepository.deleteById(id); }
}


