package com.example.school.controller;

import com.example.school.model.Subject;
import com.example.school.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "*")
public class SubjectController {
    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) { this.subjectService = subjectService; }

    @GetMapping public List<Subject> getAll() { return subjectService.getAll(); }
    @GetMapping("/{id}") public Subject getById(@PathVariable Long id) { return subjectService.getById(id); }
    @PostMapping public ResponseEntity<Subject> create(@Valid @RequestBody Subject s){ Subject created = subjectService.create(s); return ResponseEntity.created(URI.create("/api/subjects/"+created.getId())).body(created);}    
    @PutMapping("/{id}") public Subject update(@PathVariable Long id, @Valid @RequestBody Subject s){ return subjectService.update(id,s);}    
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ subjectService.delete(id); return ResponseEntity.noContent().build(); }
}


