package com.example.school.controller;

import com.example.school.model.Exam;
import com.example.school.service.ExamService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/exams")
@CrossOrigin(origins = "*")
public class ExamController {
    private final ExamService examService;

    public ExamController(ExamService examService) { this.examService = examService; }

    @GetMapping public List<Exam> getAll(){ return examService.getAll(); }
    @GetMapping("/{id}") public Exam getById(@PathVariable Long id){ return examService.getById(id); }
    @PostMapping public ResponseEntity<Exam> create(@Valid @RequestBody Exam e){ Exam created = examService.create(e); return ResponseEntity.created(URI.create("/api/exams/"+created.getId())).body(created);} 
    @PutMapping("/{id}") public Exam update(@PathVariable Long id, @Valid @RequestBody Exam e){ return examService.update(id,e);} 
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ examService.delete(id); return ResponseEntity.noContent().build(); }
}


