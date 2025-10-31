package com.example.school.controller;

import com.example.school.model.Classroom;
import com.example.school.service.ClassroomService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/classrooms")
@CrossOrigin(origins = "*")
public class ClassroomController {
    private final ClassroomService classroomService;

    public ClassroomController(ClassroomService classroomService) { this.classroomService = classroomService; }

    @GetMapping public List<Classroom> getAll(){ return classroomService.getAll(); }
    @GetMapping("/{id}") public Classroom getById(@PathVariable Long id){ return classroomService.getById(id); }
    @PostMapping public ResponseEntity<Classroom> create(@Valid @RequestBody Classroom c){ Classroom created = classroomService.create(c); return ResponseEntity.created(URI.create("/api/classrooms/"+created.getId())).body(created);} 
    @PutMapping("/{id}") public Classroom update(@PathVariable Long id, @Valid @RequestBody Classroom c){ return classroomService.update(id,c);} 
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ classroomService.delete(id); return ResponseEntity.noContent().build(); }
}


