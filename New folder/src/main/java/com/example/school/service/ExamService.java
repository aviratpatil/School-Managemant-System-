package com.example.school.service;

import com.example.school.model.Exam;
import com.example.school.repository.ExamRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ExamService {
    private final ExamRepository examRepository;

    public ExamService(ExamRepository examRepository) { this.examRepository = examRepository; }

    public List<Exam> getAll() { return examRepository.findAll(); }
    public Exam getById(Long id) { return examRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Exam not found: " + id)); }
    public Exam create(Exam e) { return examRepository.save(e); }
    public Exam update(Long id, Exam updated) {
        Exam existing = getById(id);
        existing.setTerm(updated.getTerm());
        existing.setDate(updated.getDate());
        return examRepository.save(existing);
    }
    public void delete(Long id) { examRepository.deleteById(id); }
}


