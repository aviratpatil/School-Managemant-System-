package com.example.school.service;

import com.example.school.model.Mark;
import com.example.school.repository.MarkRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class MarkService {
    private final MarkRepository markRepository;

    public MarkService(MarkRepository markRepository) { this.markRepository = markRepository; }

    public List<Mark> getAll() { return markRepository.findAll(); }
    public Mark getById(Long id) { return markRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Mark not found: " + id)); }
    public Mark create(Mark m) { return markRepository.save(m); }
    public Mark update(Long id, Mark updated) {
        Mark existing = getById(id);
        existing.setStudent(updated.getStudent());
        existing.setSubject(updated.getSubject());
        existing.setExam(updated.getExam());
        existing.setClassroom(updated.getClassroom());
        existing.setScore(updated.getScore());
        return markRepository.save(existing);
    }
    public void delete(Long id) { markRepository.deleteById(id); }
}


